package p000;

import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import java.lang.ref.WeakReference;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class u55 {

    /* JADX INFO: renamed from: a */
    public boolean f35128a;

    /* JADX INFO: renamed from: b */
    public final Object f35129b;

    /* JADX INFO: renamed from: c */
    public final Object f35130c;

    /* JADX INFO: renamed from: d */
    public Object f35131d;

    /* JADX INFO: renamed from: e */
    public Object f35132e;

    public u55() {
        this.f35129b = new Object();
        this.f35130c = new t55(this);
        this.f35131d = new WeakReference(null);
    }

    /* JADX INFO: renamed from: a */
    public static void m10615a(ft6 ft6Var) {
        List list = ft6Var.f9983a;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ((nt6) list.get(i)).m7707a();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: D */
    public final Object m10616D(m83 m83Var, pn1 pn1Var) {
        rm5 rm5Var;
        if (pn1Var instanceof rm5) {
            rm5Var = (rm5) pn1Var;
            int i = rm5Var.f30748n;
            if ((i & Integer.MIN_VALUE) != 0) {
                rm5Var.f30748n = i - Integer.MIN_VALUE;
            } else {
                rm5Var = new rm5(this, pn1Var);
            }
        } else {
            rm5Var = new rm5(this, pn1Var);
        }
        Object obj = rm5Var.f30746l;
        int i2 = rm5Var.f30748n;
        if (i2 == 0) {
            yy4.m12769w(obj);
            this.f35128a = true;
            tw3 tw3Var = new tw3(this, m83Var, null, (byte) 21);
            rm5Var.f30748n = 1;
            Object objM6129R = ka5.m6129R(tw3Var, rm5Var);
            ap1 ap1Var = ap1.f1423i;
            if (objM6129R == ap1Var) {
                return ap1Var;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(obj);
        }
        this.f35128a = false;
        return dc9.f5870a;
    }

    /* JADX INFO: renamed from: b */
    public final void m10617b(w55 w55Var, Handler handler) {
        if (this.f35128a) {
            this.f35128a = false;
            handler.removeMessages(1);
            ua6 ua6Var = w55Var.f38241g;
            long j = ua6Var == null ? 0L : ua6Var.f35350m;
            boolean z = ua6Var != null && ua6Var.f35346i == 3;
            boolean z2 = (516 & j) != 0;
            boolean z3 = (j & 514) != 0;
            if (z) {
                if (z3) {
                    mo4417i();
                }
            } else if (z2) {
                mo4418j();
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public boolean mo4416h(Intent intent) {
        w55 w55Var;
        i25 i25Var;
        KeyEvent keyEvent;
        if (Build.VERSION.SDK_INT < 27) {
            synchronized (this.f35129b) {
                w55Var = (w55) ((WeakReference) this.f35131d).get();
                i25Var = (i25) this.f35132e;
            }
            if (w55Var != null && i25Var != null && (keyEvent = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT")) != null && keyEvent.getAction() == 0) {
                i75 i75VarMo11393b = w55Var.mo11393b();
                int keyCode = keyEvent.getKeyCode();
                if (keyCode != 79 && keyCode != 85) {
                    m10617b(w55Var, i25Var);
                    return false;
                }
                if (keyEvent.getRepeatCount() != 0) {
                    m10617b(w55Var, i25Var);
                    return true;
                }
                if (!this.f35128a) {
                    this.f35128a = true;
                    i25Var.sendMessageDelayed(i25Var.obtainMessage(1, i75VarMo11393b), ViewConfiguration.getDoubleTapTimeout());
                    return true;
                }
                i25Var.removeMessages(1);
                this.f35128a = false;
                ua6 ua6Var = w55Var.f38241g;
                if (((ua6Var == null ? 0L : ua6Var.f35350m) & 32) != 0) {
                    mo4434z();
                }
                return true;
            }
        }
        return false;
    }

    public u55(zy7 zy7Var, m83 m83Var, e42 e42Var) {
        this.f35129b = zy7Var;
        this.f35130c = m83Var;
        this.f35131d = e42Var;
        this.f35132e = new d65((byte) 9);
    }

    /* JADX INFO: renamed from: A */
    public void mo4397A() {
    }

    /* JADX INFO: renamed from: C */
    public void mo4399C() {
    }

    /* JADX INFO: renamed from: g */
    public void mo4415g() {
    }

    /* JADX INFO: renamed from: i */
    public void mo4417i() {
    }

    /* JADX INFO: renamed from: j */
    public void mo4418j() {
    }

    /* JADX INFO: renamed from: n */
    public void mo4422n() {
    }

    /* JADX INFO: renamed from: s */
    public void mo4427s() {
    }

    /* JADX INFO: renamed from: z */
    public void mo4434z() {
    }

    /* JADX INFO: renamed from: B */
    public void mo4398B(long j) {
    }

    /* JADX INFO: renamed from: c */
    public void mo4411c(e45 e45Var) {
    }

    /* JADX INFO: renamed from: r */
    public void mo4426r(e45 e45Var) {
    }

    /* JADX INFO: renamed from: t */
    public void mo4428t(long j) {
    }

    /* JADX INFO: renamed from: u */
    public void mo4429u(float f) {
    }

    /* JADX INFO: renamed from: v */
    public void mo4430v(fe7 fe7Var) {
    }

    /* JADX INFO: renamed from: w */
    public void mo4431w(fe7 fe7Var) {
    }

    /* JADX INFO: renamed from: x */
    public void mo4432x(int i) {
    }

    /* JADX INFO: renamed from: y */
    public void mo4433y(int i) {
    }

    /* JADX INFO: renamed from: d */
    public void mo4412d(e45 e45Var, int i) {
    }

    /* JADX INFO: renamed from: f */
    public void mo4414f(String str, Bundle bundle) {
    }

    /* JADX INFO: renamed from: k */
    public void mo4419k(String str, Bundle bundle) {
    }

    /* JADX INFO: renamed from: l */
    public void mo4420l(String str, Bundle bundle) {
    }

    /* JADX INFO: renamed from: m */
    public void mo4421m(Uri uri, Bundle bundle) {
    }

    /* JADX INFO: renamed from: o */
    public void mo4423o(String str, Bundle bundle) {
    }

    /* JADX INFO: renamed from: p */
    public void mo4424p(String str, Bundle bundle) {
    }

    /* JADX INFO: renamed from: q */
    public void mo4425q(Uri uri, Bundle bundle) {
    }

    /* JADX INFO: renamed from: e */
    public void mo4413e(String str, Bundle bundle, ResultReceiver resultReceiver) {
    }
}
