package p000;

import android.util.Log;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ei0 implements t23 {

    /* JADX INFO: renamed from: a */
    public final ArrayList f7707a;

    /* JADX INFO: renamed from: b */
    public int f7708b;

    /* JADX INFO: renamed from: c */
    public int f7709c;

    /* JADX INFO: renamed from: d */
    public int f7710d;

    /* JADX INFO: renamed from: e */
    public int f7711e;

    /* JADX INFO: renamed from: f */
    public int f7712f;

    /* JADX INFO: renamed from: g */
    public boolean f7713g;

    /* JADX INFO: renamed from: h */
    public String f7714h;

    /* JADX INFO: renamed from: i */
    public int f7715i;

    /* JADX INFO: renamed from: j */
    public CharSequence f7716j;

    /* JADX INFO: renamed from: k */
    public int f7717k;

    /* JADX INFO: renamed from: l */
    public CharSequence f7718l;

    /* JADX INFO: renamed from: m */
    public ArrayList f7719m;

    /* JADX INFO: renamed from: n */
    public ArrayList f7720n;

    /* JADX INFO: renamed from: o */
    public boolean f7721o;

    /* JADX INFO: renamed from: p */
    public ArrayList f7722p;

    /* JADX INFO: renamed from: q */
    public final w23 f7723q;

    /* JADX INFO: renamed from: r */
    public boolean f7724r;

    /* JADX INFO: renamed from: s */
    public int f7725s;

    public ei0(w23 w23Var) {
        w23Var.m11270G();
        l23 l23Var = w23Var.f38025w;
        if (l23Var != null) {
            l23Var.f18990w.getClassLoader();
        }
        this.f7707a = new ArrayList();
        this.f7721o = false;
        this.f7725s = -1;
        this.f7723q = w23Var;
    }

    @Override // p000.t23
    /* JADX INFO: renamed from: a */
    public final boolean mo2907a(ArrayList arrayList, ArrayList arrayList2) {
        if (w23.m11260J(2)) {
            Log.v("FragmentManager", "Run: " + this);
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.f7713g) {
            return true;
        }
        this.f7723q.f38006d.add(this);
        return true;
    }

    /* JADX INFO: renamed from: b */
    public final void m2908b(g33 g33Var) {
        this.f7707a.add(g33Var);
        g33Var.f10436d = this.f7708b;
        g33Var.f10437e = this.f7709c;
        g33Var.f10438f = this.f7710d;
        g33Var.f10439g = this.f7711e;
    }

    /* JADX INFO: renamed from: c */
    public final void m2909c(int i) {
        if (this.f7713g) {
            if (w23.m11260J(2)) {
                Log.v("FragmentManager", "Bump nesting in " + this + " by " + i);
            }
            ArrayList arrayList = this.f7707a;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                g33 g33Var = (g33) arrayList.get(i2);
                j23 j23Var = g33Var.f10434b;
                if (j23Var != null) {
                    j23Var.f15563A += i;
                    if (w23.m11260J(2)) {
                        Log.v("FragmentManager", "Bump nesting of " + g33Var.f10434b + " to " + g33Var.f10434b.f15563A);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m2910d() {
        ArrayList arrayList = this.f7707a;
        int size = arrayList.size() - 1;
        while (size >= 0) {
            g33 g33Var = (g33) arrayList.get(size);
            if (g33Var.f10435c) {
                if (g33Var.f10433a == 8) {
                    g33Var.f10435c = false;
                    arrayList.remove(size - 1);
                    size--;
                } else {
                    int i = g33Var.f10434b.f15569G;
                    g33Var.f10433a = 2;
                    g33Var.f10435c = false;
                    for (int i2 = size - 1; i2 >= 0; i2--) {
                        g33 g33Var2 = (g33) arrayList.get(i2);
                        if (g33Var2.f10435c && g33Var2.f10434b.f15569G == i) {
                            arrayList.remove(i2);
                            size--;
                        }
                    }
                }
            }
            size--;
        }
    }

    /* JADX INFO: renamed from: e */
    public final int m2911e(boolean z, boolean z2) {
        if (this.f7724r) {
            fr2.m3619r("commit already called");
            return 0;
        }
        if (w23.m11260J(2)) {
            Log.v("FragmentManager", "Commit: " + this);
            PrintWriter printWriter = new PrintWriter(new pt4());
            m2913g("  ", printWriter, true);
            printWriter.close();
        }
        this.f7724r = true;
        boolean z3 = this.f7713g;
        w23 w23Var = this.f7723q;
        if (z3) {
            this.f7725s = w23Var.f38013k.getAndIncrement();
        } else {
            this.f7725s = -1;
        }
        if (z2) {
            w23Var.m11314y(this, z);
        }
        return this.f7725s;
    }

    /* JADX INFO: renamed from: f */
    public final void m2912f(int i, j23 j23Var, String str) {
        String str2 = j23Var.f15582T;
        if (str2 != null) {
            f33.m3299c(j23Var, str2);
        }
        Class<?> cls = j23Var.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
        }
        if (str != null) {
            String str3 = j23Var.f15570H;
            if (str3 != null && !str.equals(str3)) {
                StringBuilder sb = new StringBuilder("Can't change tag of fragment ");
                sb.append(j23Var);
                sb.append(": was ");
                fr2.m3619r(tc5.m10173p(sb, j23Var.f15570H, " now ", str));
                return;
            }
            j23Var.f15570H = str;
        }
        if (i != 0) {
            if (i == -1) {
                throw new IllegalArgumentException("Can't add fragment " + j23Var + " with tag " + str + " to container view with no id");
            }
            int i2 = j23Var.f15568F;
            if (i2 != 0 && i2 != i) {
                StringBuilder sb2 = new StringBuilder("Can't change container ID of fragment ");
                sb2.append(j23Var);
                int i3 = j23Var.f15568F;
                sb2.append(": was ");
                sb2.append(i3);
                sb2.append(" now ");
                sb2.append(i);
                throw new IllegalStateException(sb2.toString());
            }
            j23Var.f15568F = i;
            j23Var.f15569G = i;
        }
        m2908b(new g33(1, j23Var));
        j23Var.f15564B = this.f7723q;
    }

    /* JADX INFO: renamed from: g */
    public final void m2913g(String str, PrintWriter printWriter, boolean z) {
        String str2;
        if (z) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.f7714h);
            printWriter.print(" mIndex=");
            printWriter.print(this.f7725s);
            printWriter.print(" mCommitted=");
            printWriter.println(this.f7724r);
            if (this.f7712f != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f7712f));
            }
            if (this.f7708b != 0 || this.f7709c != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f7708b));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.f7709c));
            }
            if (this.f7710d != 0 || this.f7711e != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f7710d));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.f7711e));
            }
            if (this.f7715i != 0 || this.f7716j != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.f7715i));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.f7716j);
            }
            if (this.f7717k != 0 || this.f7718l != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.f7717k));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.f7718l);
            }
        }
        ArrayList arrayList = this.f7707a;
        if (arrayList.isEmpty()) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Operations:");
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            g33 g33Var = (g33) arrayList.get(i);
            switch (g33Var.f10433a) {
                case 0:
                    str2 = "NULL";
                    break;
                case 1:
                    str2 = "ADD";
                    break;
                case 2:
                    str2 = "REPLACE";
                    break;
                case 3:
                    str2 = "REMOVE";
                    break;
                case 4:
                    str2 = "HIDE";
                    break;
                case pv6.STRING_FIELD_NUMBER /* 5 */:
                    str2 = "SHOW";
                    break;
                case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                    str2 = "DETACH";
                    break;
                case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                    str2 = "ATTACH";
                    break;
                case pv6.BYTES_FIELD_NUMBER /* 8 */:
                    str2 = "SET_PRIMARY_NAV";
                    break;
                case 9:
                    str2 = "UNSET_PRIMARY_NAV";
                    break;
                case 10:
                    str2 = "OP_SET_MAX_LIFECYCLE";
                    break;
                default:
                    str2 = "cmd=" + g33Var.f10433a;
                    break;
            }
            printWriter.print(str);
            printWriter.print("  Op #");
            printWriter.print(i);
            printWriter.print(": ");
            printWriter.print(str2);
            printWriter.print(" ");
            printWriter.println(g33Var.f10434b);
            if (z) {
                if (g33Var.f10436d != 0 || g33Var.f10437e != 0) {
                    printWriter.print(str);
                    printWriter.print("enterAnim=#");
                    printWriter.print(Integer.toHexString(g33Var.f10436d));
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(g33Var.f10437e));
                }
                if (g33Var.f10438f != 0 || g33Var.f10439g != 0) {
                    printWriter.print(str);
                    printWriter.print("popEnterAnim=#");
                    printWriter.print(Integer.toHexString(g33Var.f10438f));
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(g33Var.f10439g));
                }
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.f7725s >= 0) {
            sb.append(" #");
            sb.append(this.f7725s);
        }
        if (this.f7714h != null) {
            sb.append(" ");
            sb.append(this.f7714h);
        }
        sb.append("}");
        return sb.toString();
    }
}
