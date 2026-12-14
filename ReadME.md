# Standalone UI source bundle

This directory contains source copies of the recovered UI packages, with
standalone-specific fixes noted below:

- `library/src/main/java/gg/vape/ui/click` (530 Java files, including its overlay classes)
- `library/src/main/java/gg/vape/ui/notification` (3 Java files)
- `source-reference/gg/vape/config/PublicProfileSettings.java`

The style definitions in the copied settings source are `Frames` and `Central`
(both use the original `0.8` option value); `Frames` is the configured default.
The source bundle is distributed under the root project's CC0 1.0 license.

## Run the demo

The demo opens an OpenGL 3.2 compatibility-profile window and renders the
original `ClickGuiMainFrame` (Central) or original `ModuleCategoryFrame`
(Frames) copied above. Press **Space** to switch between styles and close the
window to exit. In Central, click a category in the left sidebar to filter the
module list. Hover the sample module for the original delayed tooltip. To start
in Frames instead of Central:

```powershell
.\gradlew.bat run
.\gradlew.bat run --args="--frames"
```

In Central, click the Overlays control to open the original overlay selector;
use its Back control to return. Click the Settings gear to open its original
side panel and use the panel's close button to dismiss it. The standalone
sample module row is given a compact 16-unit height; the copied module renderer
and its other default dimensions remain unchanged.

For one-frame launch checks, add `--one-frame` (for example,
`.\gradlew.bat run --args="--frames --one-frame"`).

The demo builds the copied UI with the root project's source/dependency graph,
but runs in a separate Gradle project. Its host adapters provide only inert
configuration, a sample render-category module, GLFW-backed screen metrics,
native-bridge stubs, and LWJGL 3 compatibility shims. No gameplay or network
features are enabled.

Mouse movement and clicks are translated to the original `MouseInputState`,
`RenderUtils`, and `ClientSettings.handleMouseButton` paths. Rendering also
uses the original hover dispatch and `ToolTips` component; the displayed
tooltip retains the source UI's two-second hover delay. The demo queries both
GLFW window and framebuffer sizes; its projection uses framebuffer pixels,
while cursor coordinates are scaled from GLFW's top-left-origin window space
into those pixels. The original UI's `RenderUtils` conversion then yields
top-left-origin UI coordinates. Viewport and frame layouts refresh when either
size changes.

This is a minimal original rendering slice rather than the full client host:
Central's original main frame and Frames' original render-category frame are
shown. The original host's complete settings/profile/HUD lifecycle, actual
Minecraft input/window integration, and other frame categories are not
recreated.

## Integration findings

The copied sources expose two entry paths, but neither is a standalone widget:

- `Frames` is selected through `PublicProfileSettings` and routes to
  `ClientSettings.mainStack`. `ClientSettings.initializeFrames()` first calls
  `Vape.initializeRender()` and then constructs the host's HUD, module,
  profile, friends, and settings frames. `ClientSettings.renderGui()` and
  `renderHudFrames()` own the update/render/input lifecycle.
- `Central` creates `ClickGuiFrameManager`, which constructs
  `ClickGuiMainFrame` and `HudOverlaySelectorFrame`. The main-frame constructor
  immediately selects its `MODULES` page (`ClickGuiModulesPage`), so its
  construction depends on more than just the outer panel.

The common original rendering path needs `GuiComponent`/`FrameComponent`,
`GuiRenderPrimitives`, `RenderUtils`, `OpenGlBackendHolder`, the host font and
theme systems, GUI scale/screen access through `Minecraft`, and mouse/input
state. The frame base also branches between the host GLFW helper and the
legacy LWJGL 2 `GLContext`. `Central` additionally needs the module/category
and settings data used by its page constructors; `Frames` needs the registry
and initialization lifecycle that populates the frame stacks.

`compileIntegratedDemoJava` compiles the copied UI with the root project's Java
sources and dependency coordinates. Isolated host adapters replace the absent
native bridge and bridge a small set of LWJGL 2 renderer calls to LWJGL 3. The
`probeIntegratedHostRuntime` task creates both original frames and executes
their original render methods in a compatibility context; it fails the build
if initialization or rendering throws. The demo also uses a small isolated
`MGL11` compatibility adapter to route the copied renderer's legacy GL calls
to LWJGL 3. One copied overlay-input predicate is narrowly corrected in this
standalone bundle so clicks inside the Central frame reach its original
components rather than being swallowed by the backdrop listener. The demo
adapter advances the original frame lifecycle each render so overlay close
animations complete and the controller clears its active spec.
The copied mode dropdown also gets a visible options panel, relayouts its popup
and containing component while open, and restores its collapsed layout on
selection or dismissal. The host adapter updates popup hover state even when
the popup extends beyond its owning frame. The Settings reset action keeps its
original component but now renders a filled button background.
The probe checks for non-background framebuffer pixels and writes verified
captures to `build/original-ui-central.png` and `build/original-ui-frames.png`.
It also writes `build/original-ui-central-settings.png` for the overlay
backdrop/panel check.
The original host dispatches visible frames through `Frame.c()`, which runs
the frame/component render lifecycle; calling `H()` directly only drew the
Central backdrop and left the UI content blank.
It also simulates a click on the original Render sidebar control and verifies
the selection changes, then hovers the sample module until the original
tooltip becomes visible before capturing the Frames render. Pointer tests
cover 1:1, 2x framebuffer, and resized-window ratios; hover and category
clicks are checked against actual component bounds at each scale. It also opens
the original Settings overlay, checks its visible backdrop and panel bounds,
repeats layout refreshes across window/framebuffer-size changes while asserting
the original controllers remain unique, and clicks the original close button
through the input adapter. A separate resize-then-cog sequence verifies that
resizing alone does not open Settings and a single post-resize click dispatches
once and leaves exactly one Settings overlay active.
`probeOverlayNavigation` separately clicks the original Overlays control and
its Back control through the input adapter. `probeDropdownPopup` checks that a
mode popup renders its background, pushes the following layout down, and
selects an option through the input adapter.

Run the integration checks with:

```powershell
.\gradlew.bat compileIntegratedDemoJava
.\gradlew.bat probeIntegratedHostRuntime
.\gradlew.bat probeOverlayNavigation
.\gradlew.bat probeDropdownPopup
```

Create a distributable source archive with:

```powershell
.\gradlew.bat originalUiSourceArchive
```

The archive preserves the original Java files as source; it is not a compiled
standalone GUI library. The interactive demo remains a minimal visual host and
does not recreate gameplay, networking, every settings/profile frame, or the
full Minecraft input lifecycle.
