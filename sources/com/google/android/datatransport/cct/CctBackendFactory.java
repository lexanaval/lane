package com.google.android.datatransport.cct;

import android.content.Context;
import p000.h89;
import p000.hf0;
import p000.hr1;
import p000.o71;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class CctBackendFactory {
    public h89 create(hr1 hr1Var) {
        Context context = ((hf0) hr1Var).f12660a;
        hf0 hf0Var = (hf0) hr1Var;
        return new o71(context, hf0Var.f12661b, hf0Var.f12662c);
    }
}
