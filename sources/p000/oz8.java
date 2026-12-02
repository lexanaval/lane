package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class oz8 extends rx7 implements Runnable {

    /* JADX INFO: renamed from: n */
    public final long f26540n;

    public oz8(long j, nn1 nn1Var) {
        super(nn1Var, nn1Var.mo914q());
        this.f26540n = j;
    }

    @Override // p000.AbstractC0116d0, p000.b44
    /* JADX INFO: renamed from: f0 */
    public final String mo891f0() {
        return super.mo891f0() + "(timeMillis=" + this.f26540n + ')';
    }

    @Override // java.lang.Runnable
    public final void run() {
        qo1 qo1Var = this.f5314l;
        C0860x5.m11871y(qo1Var);
        vo1 vo1Var = (vo1) qo1Var.mo89O(vo1.f37347k);
        String str = vo1Var != null ? vo1Var.f37348j : null;
        String strM7222j = ml1.m7222j(this.f26540n, "Timed out waiting for ", " ms");
        if (str != null) {
            StringBuilder sbM8188p = ov6.m8188p("Coroutine \"", str, "\" ");
            if (strM7222j.length() > 0) {
                strM7222j = Character.toLowerCase(strM7222j.charAt(0)) + strM7222j.substring(1);
            }
            sbM8188p.append(strM7222j);
            strM7222j = sbM8188p.toString();
        }
        m867D(new nz8(strM7222j, this));
    }
}
