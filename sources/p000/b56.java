package p000;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.textclassifier.TextClassification;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b56 {

    /* JADX INFO: renamed from: a */
    public static final we2 f2114a = new we2(new ci5(17), (byte) 1);

    /* JADX INFO: renamed from: b */
    public static final ch1 f2115b = new ch1((byte) 7);

    /* JADX INFO: renamed from: a */
    public static final void m916a(sr8 sr8Var, Context context, boolean z, CharSequence charSequence, dx8 dx8Var, x46 x46Var, y73 y73Var) {
        if (Build.VERSION.SDK_INT < 28 || charSequence == null || dx8Var == null || x46Var == null || !(x46Var instanceof a56)) {
            y73Var.mo37c(sr8Var);
            if (charSequence == null || dx8Var == null) {
                return;
            }
            tt4.m10381g(sr8Var, context, z, charSequence, dx8Var.f6870a);
            return;
        }
        a56 a56Var = (a56) x46Var;
        long j = dx8Var.f6870a;
        Object obj = a56Var.f181h;
        xf5 xf5Var = a56Var.f178e;
        qr8 qr8Var = null;
        if (xf5Var.m12124e()) {
            qr8 qr8Var2 = (qr8) a56Var.f180g.getValue();
            if (qr8Var2 == null || !dx8.m2610c(j, qr8Var2.f29269b) || !z14.m12812k(charSequence, qr8Var2.f29268a)) {
                qr8Var2 = null;
            }
            xf5Var.mo11013g(null);
            qr8Var = qr8Var2;
        }
        if (qr8Var == null) {
            y73Var.mo37c(sr8Var);
        } else {
            ArrayList arrayList = qr8Var.f29271d;
            TextClassification textClassification = qr8Var.f29270c;
            if (!textClassification.getActions().isEmpty()) {
                sr8Var.f32770a.m8393a(new js8(obj, textClassification, 0, (Drawable) arrayList.get(0)));
            } else if ((textClassification.getIcon() != null || !TextUtils.isEmpty(textClassification.getLabel())) && (textClassification.getIntent() != null || textClassification.getOnClickListener() != null)) {
                sr8Var.f32770a.m8393a(new js8(obj, textClassification, -1, textClassification.getIcon()));
            }
            y73Var.mo37c(sr8Var);
            List actions = textClassification.getActions();
            int size = actions.size();
            for (int i = 0; i < size; i++) {
                if (i > 0) {
                    sr8Var.f32770a.m8393a(new js8(obj, textClassification, i, (Drawable) arrayList.get(i)));
                }
            }
        }
        tt4.m10381g(sr8Var, context, z, charSequence, dx8Var.f6870a);
    }

    /* JADX INFO: renamed from: b */
    public static final x46 m917b(bt4 bt4Var, k93 k93Var) {
        k93Var.m6065c0(430530635);
        if (Build.VERSION.SDK_INT < 28) {
            k93Var.m6090p(false);
            return null;
        }
        Context context = (Context) k93Var.m6078j(AbstractC0097ck.f4513b);
        qo1 qo1Var = (qo1) k93Var.m6078j(f2114a);
        boolean zM6070f = k93Var.m6070f(qo1Var) | k93Var.m6070f(context) | k93Var.m6070f(bt4Var);
        Object objM6051Q = k93Var.m6051Q();
        if (zM6070f || objM6051Q == ti1.f33974a) {
            f2115b.getClass();
            objM6051Q = new a56(qo1Var, context, k28.f17193i, bt4Var);
            k93Var.m6083l0(objM6051Q);
        }
        x46 x46Var = (x46) objM6051Q;
        k93Var.m6090p(false);
        return x46Var;
    }
}
