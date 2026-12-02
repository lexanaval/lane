package com.skiy.lane.player;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import p000.C0122d6;
import p000.fk7;
import p000.ks7;
import p000.l26;
import p000.p24;
import p000.rp8;
import p000.wn2;
import p000.zj5;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class PersonalWaveDatabase_Impl extends PersonalWaveDatabase {

    /* JADX INFO: renamed from: k */
    public final rp8 f4886k = new rp8(new zj5(this, (byte) 9));

    @Override // p000.cs7
    /* JADX INFO: renamed from: a */
    public final List mo1975a(LinkedHashMap linkedHashMap) {
        return new ArrayList();
    }

    @Override // p000.cs7
    /* JADX INFO: renamed from: b */
    public final p24 mo1976b() {
        return new p24(this, new LinkedHashMap(), new LinkedHashMap(), "personal_wave_session");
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
        linkedHashMap.put(fk7.m3566a(l26.class), wn2.f38991i);
        return linkedHashMap;
    }

    @Override // com.skiy.lane.player.PersonalWaveDatabase
    /* JADX INFO: renamed from: l */
    public final l26 mo1989l() {
        return (l26) this.f4886k.getValue();
    }
}
