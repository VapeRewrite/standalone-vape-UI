package gg.vape.ui.click;

import gg.vape.event.Event;
import gg.vape.event.EventListeners;
import gg.vape.ui.click.MouseButton;

public class GuiMouseEvent
extends Event {
    private MouseButton button;
    private static final String TO_STRING_FORMAT;
    private int mouseX;
    private int mouseY;
    private static String[] eventLabels;
    private static final EventListeners EVENT_LISTENERS;
    private boolean cancelled;

    public GuiMouseEvent(int n, int n2, MouseButton mouseButton) {
        this.mouseX = n;
        this.mouseY = n2;
        this.button = mouseButton;
    }

    static {
        GuiMouseEvent.setEventLabels(new String[3]);
        TO_STRING_FORMAT = "[%s, %s]: %s";
        EVENT_LISTENERS = new EventListeners();
    }

    public int getX() {
        return this.mouseX;
    }

    public static void setEventLabels(String[] labels) {
        eventLabels = labels;
    }

    public static EventListeners getEventListeners() {
        return EVENT_LISTENERS;
    }

    public MouseButton getAction() {
        return this.button;
    }

    @Override
    public void setCancelled(boolean bl) {
        this.cancelled = bl;
    }

    @Override
    public boolean fire() {
        return super.fire();
    }

    public static String[] getEventLabels() {
        return eventLabels;
    }

    public boolean isCancelled() {
        return this.cancelled;
    }

    public String toString() {
        return String.format(TO_STRING_FORMAT, new Object[]{this.getX(), this.getY(), this.getAction()});
    }

    @Override
    public EventListeners getListeners() {
        return EVENT_LISTENERS;
    }

    public int getY() {
        return this.mouseY;
    }
}

