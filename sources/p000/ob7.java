package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ob7 extends AbstractC0745u1 {
    public static final Parcelable.Creator<ob7> CREATOR = new kz9((byte) 15);

    /* JADX INFO: renamed from: i */
    public final String f25144i;

    /* JADX INFO: renamed from: j */
    public final String f25145j;

    /* JADX INFO: renamed from: k */
    public final q2a f25146k;

    /* JADX INFO: renamed from: l */
    public final ae0 f25147l;

    /* JADX INFO: renamed from: m */
    public final zd0 f25148m;

    /* JADX INFO: renamed from: n */
    public final be0 f25149n;

    /* JADX INFO: renamed from: o */
    public final xd0 f25150o;

    /* JADX INFO: renamed from: p */
    public final String f25151p;

    public ob7(String str, String str2, byte[] bArr, ae0 ae0Var, zd0 zd0Var, be0 be0Var, xd0 xd0Var, String str3) {
        q2a q2aVarM8633j = bArr == null ? null : q2a.m8633j(bArr.length, bArr);
        boolean z = false;
        tt4.m10382h("Must provide a response object.", (ae0Var != null && zd0Var == null && be0Var == null) || (ae0Var == null && zd0Var != null && be0Var == null) || (ae0Var == null && zd0Var == null && be0Var != null));
        if (be0Var != null || (str != null && q2aVarM8633j != null)) {
            z = true;
        }
        tt4.m10382h("Must provide id and rawId if not an error response.", z);
        this.f25144i = str;
        this.f25145j = str2;
        this.f25146k = q2aVarM8633j;
        this.f25147l = ae0Var;
        this.f25148m = zd0Var;
        this.f25149n = be0Var;
        this.f25150o = xd0Var;
        this.f25151p = str3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ob7)) {
            return false;
        }
        ob7 ob7Var = (ob7) obj;
        return sd5.m9716B(this.f25144i, ob7Var.f25144i) && sd5.m9716B(this.f25145j, ob7Var.f25145j) && sd5.m9716B(this.f25146k, ob7Var.f25146k) && sd5.m9716B(this.f25147l, ob7Var.f25147l) && sd5.m9716B(this.f25148m, ob7Var.f25148m) && sd5.m9716B(this.f25149n, ob7Var.f25149n) && sd5.m9716B(this.f25150o, ob7Var.f25150o) && sd5.m9716B(this.f25151p, ob7Var.f25151p);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f25144i, this.f25145j, this.f25146k, this.f25148m, this.f25147l, this.f25149n, this.f25150o, this.f25151p});
    }

    public final String toString() {
        q2a q2aVar = this.f25146k;
        String strM2505x = ds7.m2505x(q2aVar == null ? null : q2aVar.m8635k());
        String strValueOf = String.valueOf(this.f25147l);
        String strValueOf2 = String.valueOf(this.f25148m);
        String strValueOf3 = String.valueOf(this.f25149n);
        String strValueOf4 = String.valueOf(this.f25150o);
        StringBuilder sbM7228p = ml1.m7228p("PublicKeyCredential{\n id='", this.f25144i, "', \n type='", this.f25145j, "', \n rawId=");
        ml1.m7235w(sbM7228p, strM2505x, ", \n registerResponse=", strValueOf, ", \n signResponse=");
        ml1.m7235w(sbM7228p, strValueOf2, ", \n errorResponse=", strValueOf3, ", \n extensionsClientOutputs=");
        return ml1.m7225m(sbM7228p, strValueOf4, ", \n authenticatorAttachment='", this.f25151p, "'}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        h3a.f12128a.getClass();
        if (jo7.f16544r == null) {
            jo7.f16544r = new ri0();
        }
        synchronized (jo7.f16543q) {
        }
        throw new IllegalStateException("Must call PhenotypeContext.setContext() first");
    }
}
