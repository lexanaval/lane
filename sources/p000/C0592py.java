package p000;

import android.content.res.Resources;
import java.util.Locale;

/* JADX INFO: renamed from: py */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0592py extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f28118m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ ef5 f28119n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ ef5 f28120o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0592py(ef5 ef5Var, ef5 ef5Var2, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f28118m = b;
        this.f28119n = ef5Var;
        this.f28120o = ef5Var2;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f28118m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                ((C0592py) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                break;
            case 1:
                ((C0592py) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                break;
            case 2:
                ((C0592py) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                break;
            case 3:
                ((C0592py) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                break;
            default:
                ((C0592py) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                break;
        }
        return dc9Var;
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f28118m;
        ef5 ef5Var = this.f28120o;
        ef5 ef5Var2 = this.f28119n;
        switch (b) {
            case 0:
                return new C0592py(ef5Var2, ef5Var, nn1Var, (byte) 0);
            case 1:
                return new C0592py(ef5Var2, ef5Var, nn1Var, (byte) 1);
            case 2:
                return new C0592py(ef5Var2, ef5Var, nn1Var, (byte) 2);
            case 3:
                return new C0592py(ef5Var2, ef5Var, nn1Var, (byte) 3);
            default:
                return new C0592py(ef5Var2, ef5Var, nn1Var, (byte) 4);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        Locale localeForLanguageTag;
        byte b = this.f28118m;
        dc9 dc9Var = dc9.f5870a;
        ef5 ef5Var = this.f28120o;
        ef5 ef5Var2 = this.f28119n;
        switch (b) {
            case 0:
                yy4.m12769w(obj);
                if (((EnumC0629qy) ef5Var2.getValue()) != ((EnumC0629qy) ef5Var.getValue())) {
                    String str = ((EnumC0629qy) ef5Var2.getValue()).f29552i;
                    if (str == null || (localeForLanguageTag = Locale.forLanguageTag(str)) == null) {
                        localeForLanguageTag = Resources.getSystem().getConfiguration().getLocales().get(0);
                    }
                    Locale.setDefault(localeForLanguageTag);
                    jd4.f16073b.setValue(((EnumC0629qy) ef5Var2.getValue()).f29552i);
                    ef5Var.setValue((EnumC0629qy) ef5Var2.getValue());
                }
                break;
            case 1:
                yy4.m12769w(obj);
                r19 r19Var = (r19) ef5Var2.getValue();
                String str2 = r19Var != null ? r19Var.f29789g : null;
                bi5 bi5Var = (bi5) ef5Var.getValue();
                if (!z14.m12812k(str2, bi5Var != null ? bi5Var.f2695n : null)) {
                    ef5Var2.setValue(null);
                }
                break;
            case 2:
                yy4.m12769w(obj);
                if (((wv6) ef5Var2.getValue()).f39344a != null) {
                    ef5Var.setValue(Boolean.FALSE);
                }
                break;
            case 3:
                yy4.m12769w(obj);
                float f = hq6.f13223c;
                ((y73) ef5Var2.getValue()).mo37c(Boolean.valueOf(((rq6) ef5Var.getValue()).f31008a));
                break;
            default:
                yy4.m12769w(obj);
                if (((z57) ef5Var2.getValue()).f42948r) {
                    ((w73) ef5Var.getValue()).mo240b();
                }
                break;
        }
        return dc9Var;
    }
}
