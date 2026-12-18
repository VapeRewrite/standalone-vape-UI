package gg.vape.standalone;

import gg.vape.friend.LocalOnlineFriend;
import gg.vape.friend.PartyManager;
import gg.vape.manager.client.OnlineManager;

public final class InertOnlineManager extends OnlineManager {
    private static final PartyManager PARTY_MANAGER = new PartyManager();

    @Override
    public LocalOnlineFriend getLocalFriend() {
        return null;
    }

    @Override
    public PartyManager getPartyManager() {
        return PARTY_MANAGER;
    }
}
