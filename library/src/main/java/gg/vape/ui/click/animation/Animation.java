package gg.vape.ui.click.animation;

public abstract class Animation<T> {
    private boolean reversing;
    private long reverseDelayMillis = 0L;
    private long startTimeMillis = Long.MAX_VALUE;
    private long durationMillis;
    private static boolean animationFlag;
    private long forwardDelayMillis = 0L;

    public double getEasedProgress() {
        return -(Math.cos(Math.PI * (double)this.getProgressFraction()) - 1.0) / 2.0;
    }

    @Deprecated
    public double X() {
        return this.getEasedProgress();
    }

    public boolean isComplete() {
        return this.getProgressPercent() == 100.0;
    }

    @Deprecated
    public boolean N() {
        return this.isComplete();
    }

    public void setActive(boolean active) {
        double progress = this.getProgressPercent();
        if (active) {
            if (progress == 0.0) {
                this.startForward();
                return;
            }
            if (progress == 100.0) {
                return;
            }
        } else if (progress == 100.0) {
            this.reverse();
        }
    }

    @Deprecated
    public void u(boolean active) {
        this.setActive(active);
    }

    public boolean isReversing() {
        return this.reversing;
    }

    @Deprecated
    public boolean n() {
        return this.isReversing();
    }

    public Animation(double durationSeconds) {
        this.durationMillis = (long)(durationSeconds * 1000.0);
    }

    public static boolean isAnimationFlagInitialized() {
        boolean bl = Animation.isAnimationFlagSet();
        return true;
    }

    @Deprecated
    public static boolean Z$src$Z$cdkyx1() {
        return Animation.isAnimationFlagInitialized();
    }

    public void setReverseDelaySeconds(double seconds) {
        this.reverseDelayMillis = (long)(1000.0 * seconds);
    }

    @Deprecated
    public void g(double seconds) {
        this.setReverseDelaySeconds(seconds);
    }

    public static boolean isAnimationFlagSet() {
        return animationFlag;
    }

    @Deprecated
    public static boolean R$src$Z$c96m65() {
        return Animation.isAnimationFlagSet();
    }

    public float getProgressFraction() {
        return (float)(this.getProgressPercent() / 100.0);
    }

    @Deprecated
    public float s() {
        return this.getProgressFraction();
    }

    public void reverseImmediately() {
        this.startTimeMillis = 0L;
        this.reversing = true;
    }

    @Deprecated
    public void O() {
        this.reverseImmediately();
    }

    public boolean isAdvancing() {
        return !this.reversing && this.getProgressPercent() != 0.0;
    }

    @Deprecated
    public boolean I$src$Z$c48gtw() {
        return this.isAdvancing();
    }

    public Animation(double durationSeconds, double delaySeconds) {
        this.reverseDelayMillis = this.forwardDelayMillis = (long)(delaySeconds * 1000.0);
        this.durationMillis = (long)(durationSeconds * 1000.0);
    }

    public void setDurationSeconds(double seconds) {
        this.durationMillis = (long)(seconds * 1000.0);
    }

    @Deprecated
    public void U(double seconds) {
        this.setDurationSeconds(seconds);
    }

    public long getDurationMillis() {
        return this.durationMillis;
    }

    @Deprecated
    public long f() {
        return this.getDurationMillis();
    }

    public boolean isAnimating() {
        double progress = this.getProgressPercent();
        return progress != 0.0 && progress != 100.0;
    }

    @Deprecated
    public boolean l() {
        return this.isAnimating();
    }

    public double getProgressPercent() {
        long delayMillis = this.reversing ? this.reverseDelayMillis : this.forwardDelayMillis;
        long elapsedMillis = System.currentTimeMillis() - this.startTimeMillis - delayMillis;
        boolean delayElapsed = delayMillis > 0L && elapsedMillis + delayMillis >= 0L;
        double progress = Math.min((double)elapsedMillis / (double)this.durationMillis * 100.0, 100.0);
        if (progress < 0.0) {
            progress = delayElapsed ? 0.1 : 0.0;
        }
        if (this.reversing) {
            return 100.0 - progress;
        }
        return progress;
    }

    @Deprecated
    public double q() {
        return this.getProgressPercent();
    }

    public Animation(double durationSeconds, double forwardDelaySeconds, double reverseDelaySeconds) {
        this.durationMillis = (long)(durationSeconds * 1000.0);
        this.forwardDelayMillis = (long)(forwardDelaySeconds * 1000.0);
        this.reverseDelayMillis = (long)(reverseDelaySeconds * 1000.0);
    }

    public static void setAnimationFlag(boolean enabled) {
        animationFlag = enabled;
    }

    @Deprecated
    public static void K(boolean enabled) {
        Animation.setAnimationFlag(enabled);
    }

    public void setForwardDelaySeconds(double seconds) {
        this.forwardDelayMillis = (long)(1000.0 * seconds);
    }

    @Deprecated
    public void P(double seconds) {
        this.setForwardDelaySeconds(seconds);
    }

    public abstract T getInterpolatedValue();

    public T getValue() {
        return this.getInterpolatedValue();
    }

    public void reverse() {
        this.startTimeMillis = System.currentTimeMillis();
        this.reversing = true;
    }

    @Deprecated
    public void Z() {
        this.reverse();
    }

    public void resetToForwardStart() {
        this.startTimeMillis = 0L;
        this.reversing = false;
    }

    @Deprecated
    public void C() {
        this.resetToForwardStart();
    }

    public long getReverseDelayMillis() {
        return this.reverseDelayMillis;
    }

    @Deprecated
    public long T() {
        return this.getReverseDelayMillis();
    }

    static {
        if (Animation.isAnimationFlagSet()) {
            Animation.setAnimationFlag(true);
        }
    }

    public void startForward() {
        this.startTimeMillis = System.currentTimeMillis();
        this.reversing = false;
    }

    @Deprecated
    public void c() {
        this.startForward();
    }

    public double getForwardDelaySeconds() {
        return this.forwardDelayMillis / 1000L;
    }

    @Deprecated
    public double I() {
        return this.getForwardDelaySeconds();
    }

    public void toggleDirection() {
        double progress = this.getProgressPercent();
        if (progress == 0.0) {
            this.startForward();
            return;
        }
        if (progress == 100.0) {
            this.reverse();
            return;
        }
        long elapsedMillis = System.currentTimeMillis() - this.startTimeMillis;
        long remainingMillis = this.durationMillis - elapsedMillis;
        this.startTimeMillis = System.currentTimeMillis() - remainingMillis;
        if (this.reversing) {
            this.reversing = false;
            return;
        }
        this.reversing = true;
    }

    @Deprecated
    public void J() {
        this.toggleDirection();
    }
}
