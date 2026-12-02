package com.skiy.lane.data.local;

import com.skiy.lane.data.local.PlaylistMetadataDatabase_Impl;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import p000.C0122d6;
import p000.ej6;
import p000.fk7;
import p000.il6;
import p000.kq5;
import p000.ks7;
import p000.p24;
import p000.p91;
import p000.ql4;
import p000.rp8;
import p000.w73;
import p000.wn2;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class PlaylistMetadataDatabase_Impl extends PlaylistMetadataDatabase {

    /* JADX INFO: renamed from: k */
    public final rp8 f4870k;

    /* JADX INFO: renamed from: l */
    public final rp8 f4871l;

    /* JADX INFO: renamed from: m */
    public final rp8 f4872m;

    /* JADX INFO: renamed from: n */
    public final rp8 f4873n;

    public PlaylistMetadataDatabase_Impl() {
        final byte b = 0;
        this.f4870k = new rp8(new w73(this) { // from class: jl6

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ PlaylistMetadataDatabase_Impl f16401j;

            {
                this.f16401j = this;
            }

            @Override // p000.w73
            /* JADX INFO: renamed from: b */
            public final Object mo240b() {
                byte b2 = b;
                PlaylistMetadataDatabase_Impl playlistMetadataDatabase_Impl = this.f16401j;
                switch (b2) {
                    case 0:
                        return new il6(playlistMetadataDatabase_Impl);
                    case 1:
                        return new ej6(playlistMetadataDatabase_Impl);
                    case 2:
                        return new kq5(playlistMetadataDatabase_Impl);
                    default:
                        return new ql4(playlistMetadataDatabase_Impl);
                }
            }
        });
        final byte b2 = 1;
        this.f4871l = new rp8(new w73(this) { // from class: jl6

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ PlaylistMetadataDatabase_Impl f16401j;

            {
                this.f16401j = this;
            }

            @Override // p000.w73
            /* JADX INFO: renamed from: b */
            public final Object mo240b() {
                byte b3 = b2;
                PlaylistMetadataDatabase_Impl playlistMetadataDatabase_Impl = this.f16401j;
                switch (b3) {
                    case 0:
                        return new il6(playlistMetadataDatabase_Impl);
                    case 1:
                        return new ej6(playlistMetadataDatabase_Impl);
                    case 2:
                        return new kq5(playlistMetadataDatabase_Impl);
                    default:
                        return new ql4(playlistMetadataDatabase_Impl);
                }
            }
        });
        final byte b3 = 2;
        this.f4872m = new rp8(new w73(this) { // from class: jl6

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ PlaylistMetadataDatabase_Impl f16401j;

            {
                this.f16401j = this;
            }

            @Override // p000.w73
            /* JADX INFO: renamed from: b */
            public final Object mo240b() {
                byte b4 = b3;
                PlaylistMetadataDatabase_Impl playlistMetadataDatabase_Impl = this.f16401j;
                switch (b4) {
                    case 0:
                        return new il6(playlistMetadataDatabase_Impl);
                    case 1:
                        return new ej6(playlistMetadataDatabase_Impl);
                    case 2:
                        return new kq5(playlistMetadataDatabase_Impl);
                    default:
                        return new ql4(playlistMetadataDatabase_Impl);
                }
            }
        });
        final byte b4 = 3;
        this.f4873n = new rp8(new w73(this) { // from class: jl6

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ PlaylistMetadataDatabase_Impl f16401j;

            {
                this.f16401j = this;
            }

            @Override // p000.w73
            /* JADX INFO: renamed from: b */
            public final Object mo240b() {
                byte b5 = b4;
                PlaylistMetadataDatabase_Impl playlistMetadataDatabase_Impl = this.f16401j;
                switch (b5) {
                    case 0:
                        return new il6(playlistMetadataDatabase_Impl);
                    case 1:
                        return new ej6(playlistMetadataDatabase_Impl);
                    case 2:
                        return new kq5(playlistMetadataDatabase_Impl);
                    default:
                        return new ql4(playlistMetadataDatabase_Impl);
                }
            }
        });
    }

    @Override // p000.cs7
    /* JADX INFO: renamed from: a */
    public final List mo1975a(LinkedHashMap linkedHashMap) {
        return new ArrayList();
    }

    @Override // p000.cs7
    /* JADX INFO: renamed from: b */
    public final p24 mo1976b() {
        return new p24(this, new LinkedHashMap(), new LinkedHashMap(), "playlist_metadata", "track_metadata", "playlist_track_page", "playlist_track_page_item", "playlist_download_manifest", "playlist_download_track", "offline_track_metadata", "library_overview", "library_overview_item");
    }

    @Override // p000.cs7
    /* JADX INFO: renamed from: c */
    public final ks7 mo1977c() {
        return new C0122d6(this);
    }

    @Override // p000.cs7
    /* JADX INFO: renamed from: e */
    public final Set mo1978e() {
        return new LinkedHashSet();
    }

    @Override // p000.cs7
    /* JADX INFO: renamed from: f */
    public final LinkedHashMap mo1979f() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        p91 p91VarM3566a = fk7.m3566a(il6.class);
        wn2 wn2Var = wn2.f38991i;
        linkedHashMap.put(p91VarM3566a, wn2Var);
        linkedHashMap.put(fk7.m3566a(ej6.class), wn2Var);
        linkedHashMap.put(fk7.m3566a(kq5.class), wn2Var);
        linkedHashMap.put(fk7.m3566a(ql4.class), wn2Var);
        return linkedHashMap;
    }

    @Override // com.skiy.lane.data.local.PlaylistMetadataDatabase
    /* JADX INFO: renamed from: l */
    public final ql4 mo1980l() {
        return (ql4) this.f4873n.getValue();
    }

    @Override // com.skiy.lane.data.local.PlaylistMetadataDatabase
    /* JADX INFO: renamed from: m */
    public final kq5 mo1981m() {
        return (kq5) this.f4872m.getValue();
    }

    @Override // com.skiy.lane.data.local.PlaylistMetadataDatabase
    /* JADX INFO: renamed from: n */
    public final ej6 mo1982n() {
        return (ej6) this.f4871l.getValue();
    }

    @Override // com.skiy.lane.data.local.PlaylistMetadataDatabase
    /* JADX INFO: renamed from: o */
    public final il6 mo1983o() {
        return (il6) this.f4870k.getValue();
    }
}
