package p000;

import android.app.RemoteAction;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.os.LocaleList;
import android.view.textclassifier.TextClassification;
import android.view.textclassifier.TextClassifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class a56 implements x46 {

    /* JADX INFO: renamed from: a */
    public final qo1 f174a;

    /* JADX INFO: renamed from: b */
    public final Context f175b;

    /* JADX INFO: renamed from: c */
    public final k28 f176c;

    /* JADX INFO: renamed from: d */
    public final bt4 f177d;

    /* JADX INFO: renamed from: f */
    public TextClassifier f179f;

    /* JADX INFO: renamed from: e */
    public final xf5 f178e = new xf5();

    /* JADX INFO: renamed from: g */
    public final ky5 f180g = i15.m4847q(null);

    /* JADX INFO: renamed from: h */
    public final Object f181h = new Object();

    public a56(qo1 qo1Var, Context context, k28 k28Var, bt4 bt4Var) {
        this.f174a = qo1Var;
        this.f175b = context;
        this.f176c = k28Var;
        this.f177d = bt4Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX INFO: renamed from: a */
    public final Object m128a(CharSequence charSequence, long j, TextClassifier textClassifier, pn1 pn1Var) throws Throwable {
        y46 y46Var;
        long j2;
        CharSequence charSequence2;
        TextClassifier textClassifier2;
        xf5 xf5Var;
        Object obj;
        Object obj2;
        qr8 qr8VarM129b;
        Object obj3;
        vf5 vf5Var;
        if (pn1Var instanceof y46) {
            y46Var = (y46) pn1Var;
            int i = y46Var.f41302r;
            if ((i & Integer.MIN_VALUE) != 0) {
                y46Var.f41302r = i - Integer.MIN_VALUE;
            } else {
                y46Var = new y46(this, pn1Var);
            }
        } else {
            y46Var = new y46(this, pn1Var);
        }
        Object obj4 = y46Var.f41300p;
        int i2 = y46Var.f41302r;
        ky5 ky5Var = this.f180g;
        dc9 dc9Var = dc9.f5870a;
        xf5 xf5Var2 = this.f178e;
        ap1 ap1Var = ap1.f1423i;
        try {
            try {
                if (i2 != 0) {
                    if (i2 == 1) {
                        j2 = y46Var.f41299o;
                        xf5 xf5Var3 = y46Var.f41298n;
                        textClassifier2 = (TextClassifier) y46Var.f41297m;
                        charSequence2 = (CharSequence) y46Var.f41296l;
                        yy4.m12769w(obj4);
                        xf5Var = xf5Var3;
                    } else {
                        if (i2 != 2) {
                            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        vf5 vf5Var2 = (vf5) y46Var.f41297m;
                        qr8VarM129b = (qr8) y46Var.f41296l;
                        yy4.m12769w(obj4);
                        obj3 = null;
                        vf5Var = vf5Var2;
                    }
                    ky5Var.setValue(qr8VarM129b);
                    return dc9Var;
                }
                yy4.m12769w(obj4);
                y46Var.f41296l = charSequence;
                y46Var.f41297m = textClassifier;
                y46Var.f41298n = xf5Var2;
                j2 = j;
                y46Var.f41299o = j2;
                y46Var.f41302r = 1;
                if (xf5Var2.mo11012f(y46Var) == ap1Var) {
                    return ap1Var;
                }
                charSequence2 = charSequence;
                textClassifier2 = textClassifier;
                xf5Var = xf5Var2;
                ky5Var.setValue(qr8VarM129b);
                return dc9Var;
            } finally {
                vf5Var.mo11013g(obj3);
            }
            qr8 qr8Var = (qr8) ky5Var.getValue();
            if (qr8Var != null) {
                try {
                    if (dx8.m2610c(j2, qr8Var.f29269b) && z14.m12812k(charSequence2, qr8Var.f29268a)) {
                        xf5Var.mo11013g(null);
                        return dc9Var;
                    }
                    obj2 = null;
                } catch (Throwable th) {
                    th = th;
                    obj = null;
                    xf5Var.mo11013g(obj);
                    throw th;
                }
            } else {
                obj2 = null;
            }
            xf5Var.mo11013g(obj2);
            qr8VarM129b = m129b(charSequence2, j2, textClassifier2.classifyText(new TextClassification.Request.Builder(charSequence2, dx8.m2614g(j2), dx8.m2613f(j2)).setDefaultLocales(m130c()).build()));
            y46Var.f41296l = qr8VarM129b;
            y46Var.f41297m = xf5Var2;
            obj3 = null;
            y46Var.f41298n = null;
            y46Var.f41302r = 2;
            Object objMo11012f = xf5Var2.mo11012f(y46Var);
            vf5Var = xf5Var2;
            if (objMo11012f == ap1Var) {
                return ap1Var;
            }
        } catch (Throwable th2) {
            th = th2;
            obj = null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final qr8 m129b(CharSequence charSequence, long j, TextClassification textClassification) {
        Icon icon;
        int size = textClassification.getActions().size();
        ArrayList arrayList = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            Object obj = textClassification.getActions().get(i);
            RemoteAction remoteAction = (RemoteAction) obj;
            Drawable drawableLoadDrawable = null;
            if (i != 0 && !remoteAction.shouldShowIcon()) {
                obj = null;
            }
            RemoteAction remoteAction2 = (RemoteAction) obj;
            if (remoteAction2 != null && (icon = remoteAction2.getIcon()) != null) {
                drawableLoadDrawable = icon.loadDrawable(this.f175b);
            }
            arrayList.add(drawableLoadDrawable);
        }
        return new qr8(charSequence, j, textClassification, arrayList);
    }

    /* JADX INFO: renamed from: c */
    public final LocaleList m130c() {
        bt4 bt4Var = this.f177d;
        if (bt4Var == null) {
            return new LocaleList(i46.f13744a.m7926y().m1318a().f1636a);
        }
        ArrayList arrayList = new ArrayList(yb1.m12566V(bt4Var, 10));
        Iterator it = bt4Var.f3228i.iterator();
        while (it.hasNext()) {
            arrayList.add(((at4) it.next()).f1636a);
        }
        Locale[] localeArr = (Locale[]) arrayList.toArray(new Locale[0]);
        return new LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length));
    }

    /* JADX INFO: renamed from: d */
    public final Object m131d(CharSequence charSequence, long j, zo8 zo8Var) {
        if (charSequence.length() == 0 || dx8.m2611d(j)) {
            return dc9.f5870a;
        }
        return e65.m2782O(this.f174a, new zs0((Object) this, (Object) new C0572pe((Object) this, (Object) charSequence, j, (nn1) null, (byte) 11), (nn1) null, (byte) 10), zo8Var);
    }
}
