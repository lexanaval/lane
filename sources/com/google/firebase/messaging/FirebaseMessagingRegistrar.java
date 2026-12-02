package com.google.firebase.messaging;

import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import p000.cn8;
import p000.e65;
import p000.fr2;
import p000.g89;
import p000.i89;
import p000.iv2;
import p000.jf3;
import p000.k42;
import p000.mg1;
import p000.px7;
import p000.q02;
import p000.qd7;
import p000.uv2;
import p000.wv2;
import p000.x22;
import p000.yf1;
import p000.zf1;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class FirebaseMessagingRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-fcm";

    public static /* synthetic */ FirebaseMessaging lambda$getComponents$0(qd7 qd7Var, mg1 mg1Var) {
        iv2 iv2Var = (iv2) mg1Var.mo2304a(iv2.class);
        if (mg1Var.mo2304a(wv2.class) == null) {
            return new FirebaseMessaging(iv2Var, mg1Var.mo2306c(x22.class), mg1Var.mo2306c(jf3.class), (uv2) mg1Var.mo2304a(uv2.class), mg1Var.mo2308e(qd7Var), (cn8) mg1Var.mo2304a(cn8.class));
        }
        px7.m8567c();
        return null;
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<zf1> getComponents() {
        qd7 qd7Var = new qd7(g89.class, i89.class);
        yf1 yf1Var = new yf1(FirebaseMessaging.class, new Class[0]);
        yf1Var.f41791a = LIBRARY_NAME;
        yf1Var.m12632a(k42.m6018a(iv2.class));
        yf1Var.m12632a(new k42(0, 0, wv2.class));
        yf1Var.m12632a(new k42(0, 1, x22.class));
        yf1Var.m12632a(new k42(0, 1, jf3.class));
        yf1Var.m12632a(k42.m6018a(uv2.class));
        yf1Var.m12632a(new k42(qd7Var, 0, 1));
        yf1Var.m12632a(k42.m6018a(cn8.class));
        yf1Var.f41796f = new q02(qd7Var, (byte) 1);
        if (yf1Var.f41794d) {
            fr2.m3619r("Instantiation type has already been set.");
            return null;
        }
        yf1Var.f41794d = true;
        return Arrays.asList(yf1Var.m12633b(), e65.m2793r(LIBRARY_NAME, "26.0.2"));
    }
}
