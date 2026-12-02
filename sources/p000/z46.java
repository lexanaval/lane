package p000;

import android.os.Build;
import android.view.textclassifier.TextClassification;
import android.view.textclassifier.TextClassifier;
import android.view.textclassifier.TextSelection;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class z46 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public xf5 f42851m;

    /* JADX INFO: renamed from: n */
    public a56 f42852n;

    /* JADX INFO: renamed from: o */
    public long f42853o;

    /* JADX INFO: renamed from: p */
    public byte f42854p;

    /* JADX INFO: renamed from: q */
    public /* synthetic */ Object f42855q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ CharSequence f42856r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ long f42857s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ a56 f42858t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z46(CharSequence charSequence, long j, a56 a56Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f42856r = charSequence;
        this.f42857s = j;
        this.f42858t = a56Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((z46) mo6u((nn1) obj2, (TextClassifier) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        z46 z46Var = new z46(this.f42856r, this.f42857s, this.f42858t, nn1Var);
        z46Var.f42855q = obj;
        return z46Var;
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        long j;
        qr8 qr8Var;
        a56 a56Var;
        xf5 xf5Var;
        byte b = this.f42854p;
        if (b == 0) {
            yy4.m12769w(obj);
            TextClassifier textClassifier = (TextClassifier) this.f42855q;
            long j2 = this.f42857s;
            int iM2614g = dx8.m2614g(j2);
            int iM2613f = dx8.m2613f(j2);
            CharSequence charSequence = this.f42856r;
            TextSelection.Request.Builder builder = new TextSelection.Request.Builder(charSequence, iM2614g, iM2613f);
            a56 a56Var2 = this.f42858t;
            TextSelection.Request.Builder defaultLocales = builder.setDefaultLocales(a56Var2.m130c());
            int i = Build.VERSION.SDK_INT;
            if (i >= 31) {
                defaultLocales.setIncludeTextClassification(true);
            }
            TextSelection textSelectionSuggestSelection = textClassifier.suggestSelection(defaultLocales.build());
            long jM8900c = qr4.m8900c(textSelectionSuggestSelection.getSelectionStartIndex(), textSelectionSuggestSelection.getSelectionEndIndex());
            ap1 ap1Var = ap1.f1423i;
            if (i < 31 || textSelectionSuggestSelection.getTextClassification() == null) {
                this.f42853o = jM8900c;
                this.f42854p = (byte) 2;
                if (a56Var2.m128a(this.f42856r, jM8900c, textClassifier, this) != ap1Var) {
                    j = jM8900c;
                }
            } else {
                TextClassification textClassification = textSelectionSuggestSelection.getTextClassification();
                textClassification.getClass();
                qr8 qr8VarM129b = a56Var2.m129b(charSequence, jM8900c, textClassification);
                xf5 xf5Var2 = a56Var2.f178e;
                this.f42855q = qr8VarM129b;
                this.f42851m = xf5Var2;
                this.f42852n = a56Var2;
                this.f42853o = jM8900c;
                this.f42854p = (byte) 1;
                if (xf5Var2.mo11012f(this) != ap1Var) {
                    qr8Var = qr8VarM129b;
                    a56Var = a56Var2;
                    xf5Var = xf5Var2;
                    j = jM8900c;
                    a56Var.f180g.setValue(qr8Var);
                }
            }
            return ap1Var;
        }
        if (b == 1) {
            j = this.f42853o;
            a56Var = this.f42852n;
            xf5Var = this.f42851m;
            qr8Var = (qr8) this.f42855q;
            yy4.m12769w(obj);
            try {
                a56Var.f180g.setValue(qr8Var);
            } finally {
                xf5Var.mo11013g(null);
            }
        } else {
            if (b != 2) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = this.f42853o;
            yy4.m12769w(obj);
        }
        return new dx8(j);
    }
}
