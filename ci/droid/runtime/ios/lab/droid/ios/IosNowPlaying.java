package lab.droid.ios;

import java.util.*;
import org.robovm.apple.coregraphics.CGSize;
import org.robovm.apple.foundation.NSObject;
import org.robovm.apple.mediaplayer.*;
import org.robovm.apple.uikit.UIImage;
import org.robovm.objc.block.Block1;

/** The lock screen / Control Center now-playing card for the app's active media session (MPNowPlayingInfoCenter),
 *  and its buttons (MPRemoteCommandCenter) sent back to the session as transport controls. */
public final class IosNowPlaying implements lab.droid.NowPlaying {
    private final Map<MPRemoteCommand, NSObject> mTargets = new HashMap<MPRemoteCommand, NSObject>();
    private Commands mTo; private String mArtPath; private MPMediaItemArtwork mArt;

    public void update(String title, String artist, String album, long durationMs, long positionMs, float speed, boolean playing, String artworkPath) {
        MPNowPlayingInfo i = new MPNowPlayingInfo();
        if (title != null) i.setTitle(title);
        if (artist != null) i.setArtist(artist);
        if (album != null) i.setAlbumTitle(album);
        if (durationMs > 0) i.setPlaybackDuration(durationMs / 1000.0);
        i.setElapsedPlaybackTime(Math.max(0, positionMs) / 1000.0);
        i.setPlaybackRate(playing ? speed : 0); i.setDefaultPlaybackRate(1);
        if (artworkPath == null) { mArtPath = null; mArt = null; }
        else if (!artworkPath.equals(mArtPath)) {
            mArtPath = artworkPath; UIImage img = IosBackend.image(artworkPath);
            mArt = img == null ? null : new MPMediaItemArtwork(img);
        }
        if (mArt != null) i.setArtwork(mArt);
        MPNowPlayingInfoCenter.getDefaultCenter().setNowPlayingInfo(i);
    }

    public void commands(Set<String> names, Commands to) {
        MPRemoteCommandCenter c = MPRemoteCommandCenter.getSharedCommandCenter();
        for (Map.Entry<MPRemoteCommand, NSObject> e : mTargets.entrySet()) { e.getKey().removeTarget(e.getValue()); e.getKey().setEnabled(false); }
        mTargets.clear(); mTo = to;
        if (names == null || to == null) { MPNowPlayingInfoCenter.getDefaultCenter().setNowPlayingInfo(null); mArtPath = null; mArt = null; return; }
        for (String n : names) {
            MPRemoteCommand cmd =
                n.equals("play") ? c.getPlayCommand() : n.equals("pause") ? c.getPauseCommand() : n.equals("toggle") ? c.getTogglePlayPauseCommand()
                : n.equals("stop") ? c.getStopCommand() : n.equals("next") ? c.getNextTrackCommand() : n.equals("previous") ? c.getPreviousTrackCommand()
                : n.equals("seek") ? c.getChangePlaybackPositionCommand() : n.equals("forward") ? c.getSkipForwardCommand() : n.equals("backward") ? c.getSkipBackwardCommand() : null;
            if (cmd == null) continue;
            if (cmd instanceof MPSkipIntervalCommand) ((MPSkipIntervalCommand) cmd).setPreferredIntervals(Arrays.asList(n.equals("forward") ? 30.0 : 10.0));
            final String name = n;
            NSObject t = cmd.addTarget(new Block1<MPRemoteCommandEvent, MPRemoteCommandHandlerStatus>() {
                public MPRemoteCommandHandlerStatus invoke(MPRemoteCommandEvent ev) {
                    Commands to = mTo; if (to == null) return MPRemoteCommandHandlerStatus.NoActionableNowPlayingItem;
                    long arg = ev instanceof MPChangePlaybackPositionCommandEvent ? (long) (((MPChangePlaybackPositionCommandEvent) ev).getPositionTime() * 1000) : 0;
                    try { to.command(name, arg); } catch (Throwable x) { lab.droid.Droid.report("now playing " + name, x); return MPRemoteCommandHandlerStatus.CommandFailed; }
                    return MPRemoteCommandHandlerStatus.Success;
                }
            });
            cmd.setEnabled(true); mTargets.put(cmd, t);
        }
    }
}
