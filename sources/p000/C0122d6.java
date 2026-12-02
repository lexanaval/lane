package p000;

import com.skiy.lane.activity.ActivityDatabase_Impl;
import com.skiy.lane.data.local.PlaylistMetadataDatabase_Impl;
import com.skiy.lane.player.PersonalWaveDatabase_Impl;
import com.skiy.lane.player.PlaybackDatabase_Impl;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;

/* JADX INFO: renamed from: d6 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0122d6 extends ks7 {

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ byte f5547d = 0;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ cs7 f5548e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0122d6(ActivityDatabase_Impl activityDatabase_Impl) {
        super(1, "bef126f3b4012479e073c664e2358d9a", "ff6da6bd097962fb2b474cfd29a2f1a0");
        this.f5548e = activityDatabase_Impl;
    }

    @Override // p000.ks7
    /* JADX INFO: renamed from: a */
    public final void mo2235a(ku7 ku7Var) {
        byte b = this.f5547d;
        ku7Var.getClass();
        switch (b) {
            case 0:
                cr4.m2073i(ku7Var, "CREATE TABLE IF NOT EXISTS `activity_event` (`eventId` TEXT NOT NULL, `ownerKey` TEXT NOT NULL, `sequence` INTEGER NOT NULL, `payload` TEXT NOT NULL, PRIMARY KEY(`ownerKey`, `eventId`))");
                cr4.m2073i(ku7Var, "CREATE INDEX IF NOT EXISTS `index_activity_event_ownerKey_sequence_eventId` ON `activity_event` (`ownerKey`, `sequence`, `eventId`)");
                cr4.m2073i(ku7Var, "CREATE TABLE IF NOT EXISTS `activity_checkpoint` (`ownerKey` TEXT NOT NULL, `payload` TEXT NOT NULL, PRIMARY KEY(`ownerKey`))");
                cr4.m2073i(ku7Var, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                cr4.m2073i(ku7Var, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'bef126f3b4012479e073c664e2358d9a')");
                break;
            case 1:
                cr4.m2073i(ku7Var, "CREATE TABLE IF NOT EXISTS `personal_wave_session` (`ownerKey` TEXT NOT NULL, `sourceId` TEXT NOT NULL, `timezone` TEXT NOT NULL, `mode` TEXT NOT NULL, `requestId` TEXT NOT NULL, `expiresAt` INTEGER, `createdAt` INTEGER NOT NULL, `payload` TEXT NOT NULL, `currentIndex` INTEGER NOT NULL, `positionMs` INTEGER NOT NULL, `durationMs` INTEGER NOT NULL, `ended` INTEGER NOT NULL, PRIMARY KEY(`ownerKey`, `sourceId`, `timezone`, `mode`))");
                cr4.m2073i(ku7Var, "CREATE INDEX IF NOT EXISTS `index_personal_wave_session_ownerKey_requestId` ON `personal_wave_session` (`ownerKey`, `requestId`)");
                cr4.m2073i(ku7Var, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                cr4.m2073i(ku7Var, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'c31936f0f72bb33cd617c2982fcca299')");
                break;
            case 2:
                cr4.m2073i(ku7Var, "CREATE TABLE IF NOT EXISTS `playback_session` (`ownerKey` TEXT NOT NULL, `queueId` TEXT NOT NULL, `payload` TEXT NOT NULL, `currentIndex` INTEGER NOT NULL, `positionMs` INTEGER NOT NULL, `durationMs` INTEGER NOT NULL, `ended` INTEGER NOT NULL, PRIMARY KEY(`ownerKey`))");
                cr4.m2073i(ku7Var, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                cr4.m2073i(ku7Var, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'c808d3eae6f0aab0420d7cb0e3bd38c6')");
                break;
            default:
                cr4.m2073i(ku7Var, "CREATE TABLE IF NOT EXISTS `playlist_metadata` (`userId` TEXT NOT NULL, `playlistId` TEXT NOT NULL, `payload` TEXT NOT NULL, PRIMARY KEY(`userId`, `playlistId`))");
                cr4.m2073i(ku7Var, "CREATE TABLE IF NOT EXISTS `track_metadata` (`userId` TEXT NOT NULL, `platform` TEXT NOT NULL, `songId` TEXT NOT NULL, `payload` TEXT NOT NULL, PRIMARY KEY(`userId`, `platform`, `songId`))");
                cr4.m2073i(ku7Var, "CREATE TABLE IF NOT EXISTS `playlist_track_page` (`userId` TEXT NOT NULL, `playlistId` TEXT NOT NULL, `page` INTEGER NOT NULL, `pageSize` INTEGER NOT NULL, `responsePage` INTEGER NOT NULL, `responsePageSize` INTEGER NOT NULL, `totalItems` INTEGER NOT NULL, `totalPages` INTEGER NOT NULL, `itemCount` INTEGER NOT NULL, PRIMARY KEY(`userId`, `playlistId`, `page`, `pageSize`), FOREIGN KEY(`userId`, `playlistId`) REFERENCES `playlist_metadata`(`userId`, `playlistId`) ON UPDATE NO ACTION ON DELETE CASCADE )");
                cr4.m2073i(ku7Var, "CREATE TABLE IF NOT EXISTS `playlist_track_page_item` (`userId` TEXT NOT NULL, `playlistId` TEXT NOT NULL, `page` INTEGER NOT NULL, `pageSize` INTEGER NOT NULL, `position` INTEGER NOT NULL, `platform` TEXT NOT NULL, `songId` TEXT NOT NULL, `trackPayload` TEXT NOT NULL, PRIMARY KEY(`userId`, `playlistId`, `page`, `pageSize`, `position`), FOREIGN KEY(`userId`, `playlistId`, `page`, `pageSize`) REFERENCES `playlist_track_page`(`userId`, `playlistId`, `page`, `pageSize`) ON UPDATE NO ACTION ON DELETE CASCADE , FOREIGN KEY(`userId`, `platform`, `songId`) REFERENCES `track_metadata`(`userId`, `platform`, `songId`) ON UPDATE NO ACTION ON DELETE CASCADE )");
                cr4.m2073i(ku7Var, "CREATE INDEX IF NOT EXISTS `index_playlist_track_page_item_userId_platform_songId` ON `playlist_track_page_item` (`userId`, `platform`, `songId`)");
                cr4.m2073i(ku7Var, "CREATE TABLE IF NOT EXISTS `playlist_download_manifest` (`owner` TEXT NOT NULL, `platform` TEXT NOT NULL, `playlistId` TEXT NOT NULL, `payload` TEXT NOT NULL, `collectionType` TEXT NOT NULL, `albumPayload` TEXT, PRIMARY KEY(`owner`, `collectionType`, `platform`, `playlistId`))");
                cr4.m2073i(ku7Var, "CREATE TABLE IF NOT EXISTS `playlist_download_track` (`owner` TEXT NOT NULL, `collectionPlatform` TEXT NOT NULL, `playlistId` TEXT NOT NULL, `platform` TEXT NOT NULL, `songId` TEXT NOT NULL, `position` INTEGER NOT NULL, `payload` TEXT NOT NULL, `collectionType` TEXT NOT NULL, PRIMARY KEY(`owner`, `collectionType`, `collectionPlatform`, `playlistId`, `platform`, `songId`), FOREIGN KEY(`owner`, `collectionType`, `collectionPlatform`, `playlistId`) REFERENCES `playlist_download_manifest`(`owner`, `collectionType`, `platform`, `playlistId`) ON UPDATE NO ACTION ON DELETE CASCADE )");
                cr4.m2073i(ku7Var, "CREATE TABLE IF NOT EXISTS `offline_track_metadata` (`owner` TEXT NOT NULL, `platform` TEXT NOT NULL, `songId` TEXT NOT NULL, `payload` TEXT NOT NULL, PRIMARY KEY(`owner`, `platform`, `songId`))");
                cr4.m2073i(ku7Var, "CREATE TABLE IF NOT EXISTS `library_overview` (`owner` TEXT NOT NULL, `likedTracksCount` INTEGER NOT NULL, PRIMARY KEY(`owner`))");
                cr4.m2073i(ku7Var, "CREATE TABLE IF NOT EXISTS `library_overview_item` (`owner` TEXT NOT NULL, `position` INTEGER NOT NULL, `payload` TEXT NOT NULL, PRIMARY KEY(`owner`, `position`), FOREIGN KEY(`owner`) REFERENCES `library_overview`(`owner`) ON UPDATE NO ACTION ON DELETE CASCADE )");
                cr4.m2073i(ku7Var, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                cr4.m2073i(ku7Var, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'ddd35011b8e26556f0c7d134cfc5ffee')");
                break;
        }
    }

    @Override // p000.ks7
    /* JADX INFO: renamed from: b */
    public final void mo2236b(ku7 ku7Var) {
        byte b = this.f5547d;
        ku7Var.getClass();
        switch (b) {
            case 0:
                cr4.m2073i(ku7Var, "DROP TABLE IF EXISTS `activity_event`");
                cr4.m2073i(ku7Var, "DROP TABLE IF EXISTS `activity_checkpoint`");
                break;
            case 1:
                cr4.m2073i(ku7Var, "DROP TABLE IF EXISTS `personal_wave_session`");
                break;
            case 2:
                cr4.m2073i(ku7Var, "DROP TABLE IF EXISTS `playback_session`");
                break;
            default:
                cr4.m2073i(ku7Var, "DROP TABLE IF EXISTS `playlist_metadata`");
                cr4.m2073i(ku7Var, "DROP TABLE IF EXISTS `track_metadata`");
                cr4.m2073i(ku7Var, "DROP TABLE IF EXISTS `playlist_track_page`");
                cr4.m2073i(ku7Var, "DROP TABLE IF EXISTS `playlist_track_page_item`");
                cr4.m2073i(ku7Var, "DROP TABLE IF EXISTS `playlist_download_manifest`");
                cr4.m2073i(ku7Var, "DROP TABLE IF EXISTS `playlist_download_track`");
                cr4.m2073i(ku7Var, "DROP TABLE IF EXISTS `offline_track_metadata`");
                cr4.m2073i(ku7Var, "DROP TABLE IF EXISTS `library_overview`");
                cr4.m2073i(ku7Var, "DROP TABLE IF EXISTS `library_overview_item`");
                break;
        }
    }

    @Override // p000.ks7
    /* JADX INFO: renamed from: c */
    public final void mo2237c(ku7 ku7Var) {
        byte b = this.f5547d;
        ku7Var.getClass();
    }

    @Override // p000.ks7
    /* JADX INFO: renamed from: d */
    public final void mo2238d(ku7 ku7Var) {
        byte b = this.f5547d;
        cs7 cs7Var = this.f5548e;
        ku7Var.getClass();
        switch (b) {
            case 0:
                ((ActivityDatabase_Impl) cs7Var).m2106i(ku7Var);
                break;
            case 1:
                ((PersonalWaveDatabase_Impl) cs7Var).m2106i(ku7Var);
                break;
            case 2:
                ((PlaybackDatabase_Impl) cs7Var).m2106i(ku7Var);
                break;
            default:
                cr4.m2073i(ku7Var, "PRAGMA foreign_keys = ON");
                ((PlaylistMetadataDatabase_Impl) cs7Var).m2106i(ku7Var);
                break;
        }
    }

    @Override // p000.ks7
    /* JADX INFO: renamed from: e */
    public final void mo2239e(ku7 ku7Var) {
        byte b = this.f5547d;
        ku7Var.getClass();
    }

    @Override // p000.ks7
    /* JADX INFO: renamed from: f */
    public final void mo2240f(ku7 ku7Var) {
        byte b = this.f5547d;
        ku7Var.getClass();
        switch (b) {
            case 0:
                jo7.m5814u(ku7Var);
                break;
            case 1:
                jo7.m5814u(ku7Var);
                break;
            case 2:
                jo7.m5814u(ku7Var);
                break;
            default:
                jo7.m5814u(ku7Var);
                break;
        }
    }

    @Override // p000.ks7
    /* JADX INFO: renamed from: g */
    public final js7 mo2241g(ku7 ku7Var) {
        byte b = this.f5547d;
        ku7Var.getClass();
        switch (b) {
            case 0:
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("eventId", new zp8(2, 1, "eventId", "TEXT", null, true));
                linkedHashMap.put("ownerKey", new zp8(1, 1, "ownerKey", "TEXT", null, true));
                linkedHashMap.put("sequence", new zp8(0, 1, "sequence", "INTEGER", null, true));
                linkedHashMap.put("payload", new zp8(0, 1, "payload", "TEXT", null, true));
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                linkedHashSet2.add(new bq8("index_activity_event_ownerKey_sequence_eventId", false, zl5.m13005E("ownerKey", "sequence", "eventId"), zl5.m13005E("ASC", "ASC", "ASC")));
                cq8 cq8Var = new cq8("activity_event", linkedHashMap, linkedHashSet, linkedHashSet2);
                cq8 cq8VarM9402t = rq4.m9402t(ku7Var, "activity_event");
                if (!cq8Var.equals(cq8VarM9402t)) {
                    return new js7(false, "activity_event(com.skiy.lane.activity.ActivityEventEntity).\n Expected:\n" + cq8Var + "\n Found:\n" + cq8VarM9402t);
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                linkedHashMap2.put("ownerKey", new zp8(1, 1, "ownerKey", "TEXT", null, true));
                linkedHashMap2.put("payload", new zp8(0, 1, "payload", "TEXT", null, true));
                cq8 cq8Var2 = new cq8("activity_checkpoint", linkedHashMap2, new LinkedHashSet(), new LinkedHashSet());
                cq8 cq8VarM9402t2 = rq4.m9402t(ku7Var, "activity_checkpoint");
                if (cq8Var2.equals(cq8VarM9402t2)) {
                    return new js7(true, (String) null);
                }
                return new js7(false, "activity_checkpoint(com.skiy.lane.activity.ActivityCheckpointEntity).\n Expected:\n" + cq8Var2 + "\n Found:\n" + cq8VarM9402t2);
            case 1:
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                linkedHashMap3.put("ownerKey", new zp8(1, 1, "ownerKey", "TEXT", null, true));
                linkedHashMap3.put("sourceId", new zp8(2, 1, "sourceId", "TEXT", null, true));
                linkedHashMap3.put("timezone", new zp8(3, 1, "timezone", "TEXT", null, true));
                linkedHashMap3.put("mode", new zp8(4, 1, "mode", "TEXT", null, true));
                linkedHashMap3.put("requestId", new zp8(0, 1, "requestId", "TEXT", null, true));
                linkedHashMap3.put("expiresAt", new zp8(0, 1, "expiresAt", "INTEGER", null, false));
                linkedHashMap3.put("createdAt", new zp8(0, 1, "createdAt", "INTEGER", null, true));
                linkedHashMap3.put("payload", new zp8(0, 1, "payload", "TEXT", null, true));
                linkedHashMap3.put("currentIndex", new zp8(0, 1, "currentIndex", "INTEGER", null, true));
                linkedHashMap3.put("positionMs", new zp8(0, 1, "positionMs", "INTEGER", null, true));
                linkedHashMap3.put("durationMs", new zp8(0, 1, "durationMs", "INTEGER", null, true));
                linkedHashMap3.put("ended", new zp8(0, 1, "ended", "INTEGER", null, true));
                LinkedHashSet linkedHashSet3 = new LinkedHashSet();
                LinkedHashSet linkedHashSet4 = new LinkedHashSet();
                linkedHashSet4.add(new bq8("index_personal_wave_session_ownerKey_requestId", false, zl5.m13005E("ownerKey", "requestId"), zl5.m13005E("ASC", "ASC")));
                cq8 cq8Var3 = new cq8("personal_wave_session", linkedHashMap3, linkedHashSet3, linkedHashSet4);
                cq8 cq8VarM9402t3 = rq4.m9402t(ku7Var, "personal_wave_session");
                if (cq8Var3.equals(cq8VarM9402t3)) {
                    return new js7(true, (String) null);
                }
                return new js7(false, "personal_wave_session(com.skiy.lane.player.PersonalWaveSessionEntity).\n Expected:\n" + cq8Var3 + "\n Found:\n" + cq8VarM9402t3);
            case 2:
                LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                linkedHashMap4.put("ownerKey", new zp8(1, 1, "ownerKey", "TEXT", null, true));
                linkedHashMap4.put("queueId", new zp8(0, 1, "queueId", "TEXT", null, true));
                linkedHashMap4.put("payload", new zp8(0, 1, "payload", "TEXT", null, true));
                linkedHashMap4.put("currentIndex", new zp8(0, 1, "currentIndex", "INTEGER", null, true));
                linkedHashMap4.put("positionMs", new zp8(0, 1, "positionMs", "INTEGER", null, true));
                linkedHashMap4.put("durationMs", new zp8(0, 1, "durationMs", "INTEGER", null, true));
                linkedHashMap4.put("ended", new zp8(0, 1, "ended", "INTEGER", null, true));
                cq8 cq8Var4 = new cq8("playback_session", linkedHashMap4, new LinkedHashSet(), new LinkedHashSet());
                cq8 cq8VarM9402t4 = rq4.m9402t(ku7Var, "playback_session");
                if (cq8Var4.equals(cq8VarM9402t4)) {
                    return new js7(true, (String) null);
                }
                return new js7(false, "playback_session(com.skiy.lane.player.PlaybackSessionEntity).\n Expected:\n" + cq8Var4 + "\n Found:\n" + cq8VarM9402t4);
            default:
                LinkedHashMap linkedHashMap5 = new LinkedHashMap();
                linkedHashMap5.put("userId", new zp8(1, 1, "userId", "TEXT", null, true));
                linkedHashMap5.put("playlistId", new zp8(2, 1, "playlistId", "TEXT", null, true));
                linkedHashMap5.put("payload", new zp8(0, 1, "payload", "TEXT", null, true));
                cq8 cq8Var5 = new cq8("playlist_metadata", linkedHashMap5, new LinkedHashSet(), new LinkedHashSet());
                cq8 cq8VarM9402t5 = rq4.m9402t(ku7Var, "playlist_metadata");
                if (!cq8Var5.equals(cq8VarM9402t5)) {
                    return new js7(false, "playlist_metadata(com.skiy.lane.data.local.PlaylistMetadataEntity).\n Expected:\n" + cq8Var5 + "\n Found:\n" + cq8VarM9402t5);
                }
                LinkedHashMap linkedHashMap6 = new LinkedHashMap();
                linkedHashMap6.put("userId", new zp8(1, 1, "userId", "TEXT", null, true));
                linkedHashMap6.put("platform", new zp8(2, 1, "platform", "TEXT", null, true));
                linkedHashMap6.put("songId", new zp8(3, 1, "songId", "TEXT", null, true));
                linkedHashMap6.put("payload", new zp8(0, 1, "payload", "TEXT", null, true));
                cq8 cq8Var6 = new cq8("track_metadata", linkedHashMap6, new LinkedHashSet(), new LinkedHashSet());
                cq8 cq8VarM9402t6 = rq4.m9402t(ku7Var, "track_metadata");
                if (!cq8Var6.equals(cq8VarM9402t6)) {
                    return new js7(false, "track_metadata(com.skiy.lane.data.local.TrackMetadataEntity).\n Expected:\n" + cq8Var6 + "\n Found:\n" + cq8VarM9402t6);
                }
                LinkedHashMap linkedHashMap7 = new LinkedHashMap();
                linkedHashMap7.put("userId", new zp8(1, 1, "userId", "TEXT", null, true));
                linkedHashMap7.put("playlistId", new zp8(2, 1, "playlistId", "TEXT", null, true));
                linkedHashMap7.put("page", new zp8(3, 1, "page", "INTEGER", null, true));
                linkedHashMap7.put("pageSize", new zp8(4, 1, "pageSize", "INTEGER", null, true));
                linkedHashMap7.put("responsePage", new zp8(0, 1, "responsePage", "INTEGER", null, true));
                linkedHashMap7.put("responsePageSize", new zp8(0, 1, "responsePageSize", "INTEGER", null, true));
                linkedHashMap7.put("totalItems", new zp8(0, 1, "totalItems", "INTEGER", null, true));
                linkedHashMap7.put("totalPages", new zp8(0, 1, "totalPages", "INTEGER", null, true));
                linkedHashMap7.put("itemCount", new zp8(0, 1, "itemCount", "INTEGER", null, true));
                LinkedHashSet linkedHashSet5 = new LinkedHashSet();
                linkedHashSet5.add(new aq8("playlist_metadata", "CASCADE", "NO ACTION", zl5.m13005E("userId", "playlistId"), zl5.m13005E("userId", "playlistId")));
                cq8 cq8Var7 = new cq8("playlist_track_page", linkedHashMap7, linkedHashSet5, new LinkedHashSet());
                cq8 cq8VarM9402t7 = rq4.m9402t(ku7Var, "playlist_track_page");
                if (!cq8Var7.equals(cq8VarM9402t7)) {
                    return new js7(false, "playlist_track_page(com.skiy.lane.data.local.PlaylistTrackPageEntity).\n Expected:\n" + cq8Var7 + "\n Found:\n" + cq8VarM9402t7);
                }
                LinkedHashMap linkedHashMap8 = new LinkedHashMap();
                linkedHashMap8.put("userId", new zp8(1, 1, "userId", "TEXT", null, true));
                linkedHashMap8.put("playlistId", new zp8(2, 1, "playlistId", "TEXT", null, true));
                linkedHashMap8.put("page", new zp8(3, 1, "page", "INTEGER", null, true));
                linkedHashMap8.put("pageSize", new zp8(4, 1, "pageSize", "INTEGER", null, true));
                linkedHashMap8.put("position", new zp8(5, 1, "position", "INTEGER", null, true));
                linkedHashMap8.put("platform", new zp8(0, 1, "platform", "TEXT", null, true));
                linkedHashMap8.put("songId", new zp8(0, 1, "songId", "TEXT", null, true));
                linkedHashMap8.put("trackPayload", new zp8(0, 1, "trackPayload", "TEXT", null, true));
                LinkedHashSet linkedHashSet6 = new LinkedHashSet();
                linkedHashSet6.add(new aq8("playlist_track_page", "CASCADE", "NO ACTION", zl5.m13005E("userId", "playlistId", "page", "pageSize"), zl5.m13005E("userId", "playlistId", "page", "pageSize")));
                linkedHashSet6.add(new aq8("track_metadata", "CASCADE", "NO ACTION", zl5.m13005E("userId", "platform", "songId"), zl5.m13005E("userId", "platform", "songId")));
                LinkedHashSet linkedHashSet7 = new LinkedHashSet();
                linkedHashSet7.add(new bq8("index_playlist_track_page_item_userId_platform_songId", false, zl5.m13005E("userId", "platform", "songId"), zl5.m13005E("ASC", "ASC", "ASC")));
                cq8 cq8Var8 = new cq8("playlist_track_page_item", linkedHashMap8, linkedHashSet6, linkedHashSet7);
                cq8 cq8VarM9402t8 = rq4.m9402t(ku7Var, "playlist_track_page_item");
                if (!cq8Var8.equals(cq8VarM9402t8)) {
                    return new js7(false, "playlist_track_page_item(com.skiy.lane.data.local.PlaylistTrackPageItemEntity).\n Expected:\n" + cq8Var8 + "\n Found:\n" + cq8VarM9402t8);
                }
                LinkedHashMap linkedHashMap9 = new LinkedHashMap();
                linkedHashMap9.put("owner", new zp8(1, 1, "owner", "TEXT", null, true));
                linkedHashMap9.put("platform", new zp8(3, 1, "platform", "TEXT", null, true));
                linkedHashMap9.put("playlistId", new zp8(4, 1, "playlistId", "TEXT", null, true));
                linkedHashMap9.put("payload", new zp8(0, 1, "payload", "TEXT", null, true));
                linkedHashMap9.put("collectionType", new zp8(2, 1, "collectionType", "TEXT", null, true));
                linkedHashMap9.put("albumPayload", new zp8(0, 1, "albumPayload", "TEXT", null, false));
                cq8 cq8Var9 = new cq8("playlist_download_manifest", linkedHashMap9, new LinkedHashSet(), new LinkedHashSet());
                cq8 cq8VarM9402t9 = rq4.m9402t(ku7Var, "playlist_download_manifest");
                if (!cq8Var9.equals(cq8VarM9402t9)) {
                    return new js7(false, "playlist_download_manifest(com.skiy.lane.data.local.PlaylistDownloadManifestEntity).\n Expected:\n" + cq8Var9 + "\n Found:\n" + cq8VarM9402t9);
                }
                LinkedHashMap linkedHashMap10 = new LinkedHashMap();
                linkedHashMap10.put("owner", new zp8(1, 1, "owner", "TEXT", null, true));
                linkedHashMap10.put("collectionPlatform", new zp8(3, 1, "collectionPlatform", "TEXT", null, true));
                linkedHashMap10.put("playlistId", new zp8(4, 1, "playlistId", "TEXT", null, true));
                linkedHashMap10.put("platform", new zp8(5, 1, "platform", "TEXT", null, true));
                linkedHashMap10.put("songId", new zp8(6, 1, "songId", "TEXT", null, true));
                linkedHashMap10.put("position", new zp8(0, 1, "position", "INTEGER", null, true));
                linkedHashMap10.put("payload", new zp8(0, 1, "payload", "TEXT", null, true));
                linkedHashMap10.put("collectionType", new zp8(2, 1, "collectionType", "TEXT", null, true));
                LinkedHashSet linkedHashSet8 = new LinkedHashSet();
                linkedHashSet8.add(new aq8("playlist_download_manifest", "CASCADE", "NO ACTION", zl5.m13005E("owner", "collectionType", "collectionPlatform", "playlistId"), zl5.m13005E("owner", "collectionType", "platform", "playlistId")));
                cq8 cq8Var10 = new cq8("playlist_download_track", linkedHashMap10, linkedHashSet8, new LinkedHashSet());
                cq8 cq8VarM9402t10 = rq4.m9402t(ku7Var, "playlist_download_track");
                if (!cq8Var10.equals(cq8VarM9402t10)) {
                    return new js7(false, "playlist_download_track(com.skiy.lane.data.local.PlaylistDownloadTrackEntity).\n Expected:\n" + cq8Var10 + "\n Found:\n" + cq8VarM9402t10);
                }
                LinkedHashMap linkedHashMap11 = new LinkedHashMap();
                linkedHashMap11.put("owner", new zp8(1, 1, "owner", "TEXT", null, true));
                linkedHashMap11.put("platform", new zp8(2, 1, "platform", "TEXT", null, true));
                linkedHashMap11.put("songId", new zp8(3, 1, "songId", "TEXT", null, true));
                linkedHashMap11.put("payload", new zp8(0, 1, "payload", "TEXT", null, true));
                cq8 cq8Var11 = new cq8("offline_track_metadata", linkedHashMap11, new LinkedHashSet(), new LinkedHashSet());
                cq8 cq8VarM9402t11 = rq4.m9402t(ku7Var, "offline_track_metadata");
                if (!cq8Var11.equals(cq8VarM9402t11)) {
                    return new js7(false, "offline_track_metadata(com.skiy.lane.data.local.OfflineTrackMetadataEntity).\n Expected:\n" + cq8Var11 + "\n Found:\n" + cq8VarM9402t11);
                }
                LinkedHashMap linkedHashMap12 = new LinkedHashMap();
                linkedHashMap12.put("owner", new zp8(1, 1, "owner", "TEXT", null, true));
                linkedHashMap12.put("likedTracksCount", new zp8(0, 1, "likedTracksCount", "INTEGER", null, true));
                cq8 cq8Var12 = new cq8("library_overview", linkedHashMap12, new LinkedHashSet(), new LinkedHashSet());
                cq8 cq8VarM9402t12 = rq4.m9402t(ku7Var, "library_overview");
                if (!cq8Var12.equals(cq8VarM9402t12)) {
                    return new js7(false, "library_overview(com.skiy.lane.data.local.LibraryOverviewEntity).\n Expected:\n" + cq8Var12 + "\n Found:\n" + cq8VarM9402t12);
                }
                LinkedHashMap linkedHashMap13 = new LinkedHashMap();
                linkedHashMap13.put("owner", new zp8(1, 1, "owner", "TEXT", null, true));
                linkedHashMap13.put("position", new zp8(2, 1, "position", "INTEGER", null, true));
                linkedHashMap13.put("payload", new zp8(0, 1, "payload", "TEXT", null, true));
                LinkedHashSet linkedHashSet9 = new LinkedHashSet();
                linkedHashSet9.add(new aq8("library_overview", "CASCADE", "NO ACTION", zl5.m13004D("owner"), zl5.m13004D("owner")));
                cq8 cq8Var13 = new cq8("library_overview_item", linkedHashMap13, linkedHashSet9, new LinkedHashSet());
                cq8 cq8VarM9402t13 = rq4.m9402t(ku7Var, "library_overview_item");
                if (cq8Var13.equals(cq8VarM9402t13)) {
                    return new js7(true, (String) null);
                }
                return new js7(false, "library_overview_item(com.skiy.lane.data.local.LibraryOverviewItemEntity).\n Expected:\n" + cq8Var13 + "\n Found:\n" + cq8VarM9402t13);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0122d6(PersonalWaveDatabase_Impl personalWaveDatabase_Impl) {
        super(1, "c31936f0f72bb33cd617c2982fcca299", "1c896daa8c03cd8d60c84ab4b0627c26");
        this.f5548e = personalWaveDatabase_Impl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0122d6(PlaybackDatabase_Impl playbackDatabase_Impl) {
        super(1, "c808d3eae6f0aab0420d7cb0e3bd38c6", "a3f593ae7f475e8f5440032d6db77c5a");
        this.f5548e = playbackDatabase_Impl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0122d6(PlaylistMetadataDatabase_Impl playlistMetadataDatabase_Impl) {
        super(5, "ddd35011b8e26556f0c7d134cfc5ffee", "b9a000485a1faa329e73c582fb51fcd8");
        this.f5548e = playlistMetadataDatabase_Impl;
    }
}
