package com.google.android.filament;

import p000.fr2;
import p000.ov6;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class Fence {

    /* JADX INFO: renamed from: a */
    public long f4716a;

    private static native int nWait(long j, int i, long j2);

    /* JADX INFO: renamed from: a */
    public final int m1860a() {
        long j = this.f4716a;
        if (j == 0) {
            fr2.m3619r("Calling method on destroyed Fence");
            return 0;
        }
        int iNWait = nWait(j, ov6.m8171B(2), 0L);
        if (iNWait != -1) {
            if (iNWait == 0) {
                return 2;
            }
            if (iNWait == 1) {
                return 3;
            }
        }
        return 1;
    }
}
