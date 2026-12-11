package org.ugreenresearch.t6sstudio;

/** Explicit pause -> confirmed state -> play. No Bluetooth packets or gesture inference. */
public final class MediaHandoff {
    public interface End {
        void requireAvailable(boolean target) throws Exception;
        void pauseAndConfirm() throws Exception;
        void playAndConfirm() throws Exception;
    }
    public static void transfer(End source,End target) throws Exception {
        source.requireAvailable(false);target.requireAvailable(true);
        source.pauseAndConfirm();target.playAndConfirm();
    }
}
