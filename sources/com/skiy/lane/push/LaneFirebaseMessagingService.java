package com.skiy.lane.push;

import com.google.firebase.messaging.FirebaseMessagingService;
import java.util.HashMap;
import p000.a25;
import p000.hm7;
import p000.j05;
import p000.jc7;
import p000.mg8;
import p000.tw3;
import p000.uc7;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class LaneFirebaseMessagingService extends FirebaseMessagingService {
    @Override // com.google.firebase.messaging.FirebaseMessagingService
    /* JADX INFO: renamed from: c */
    public final void mo1971c() {
        Object value;
        jc7 jc7VarM5560a;
        mg8 mg8Var = (mg8) uc7.f35428b.f15462j;
        do {
            value = mg8Var.getValue();
            jc7VarM5560a = (jc7) value;
            if (!jc7VarM5560a.f16021h || jc7VarM5560a.f16022i != null) {
                jc7VarM5560a = jc7.m5560a(jc7VarM5560a, null, 0L, 0L, jc7VarM5560a.f16017d + 1, 0L, null, null, null, null, null, null, null, null, null, 0L, 65527);
            }
        } while (!mg8Var.m7179k(value, jc7VarM5560a));
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    /* JADX INFO: renamed from: d */
    public final void mo1972d(hm7 hm7Var) {
        uc7 uc7Var = uc7.f35427a;
        HashMap mapM4620b = hm7Var.m4620b();
        j05 j05Var = uc7.f35428b;
        j05Var.getClass();
        j05Var.m5416v(mapM4620b, false);
        a25.m69w(new tw3(this, hm7Var, null, (byte) 8));
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    /* JADX INFO: renamed from: e */
    public final void mo1973e(String str) {
        str.getClass();
        uc7 uc7Var = uc7.f35427a;
        uc7.m10672a();
    }
}
