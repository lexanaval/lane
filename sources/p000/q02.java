package p000;

import android.content.Context;
import com.google.firebase.messaging.FirebaseMessagingRegistrar;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class q02 implements qg1 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f28182i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ qd7 f28183j;

    public /* synthetic */ q02(qd7 qd7Var, byte b) {
        this.f28182i = b;
        this.f28183j = qd7Var;
    }

    @Override // p000.qg1
    /* JADX INFO: renamed from: f */
    public final Object mo1149f(dc1 dc1Var) {
        byte b = this.f28182i;
        qd7 qd7Var = this.f28183j;
        switch (b) {
            case 0:
                return new s02((Context) dc1Var.mo2304a(Context.class), ((iv2) dc1Var.mo2304a(iv2.class)).m5319c(), dc1Var.mo2305b(qd7.m8700a(hf3.class)), dc1Var.mo2306c(x22.class), (Executor) dc1Var.mo2309f(qd7Var));
            default:
                return FirebaseMessagingRegistrar.lambda$getComponents$0(qd7Var, dc1Var);
        }
    }
}
