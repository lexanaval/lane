package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class i62 extends RuntimeException {

    /* JADX INFO: renamed from: i */
    public final li1 f13826i;

    public i62(li1 li1Var) {
        this.f13826i = li1Var;
        if (li1Var.f19787b) {
            return;
        }
        int[] iArr = {201, 202, 204, 206, 207, 125, -127, 126665345, 200};
        List list = li1Var.f19786a;
        int size = list.size();
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i < size) {
            int i2 = i + 1;
            mi1 mi1Var = (mi1) list.get(i);
            if (!r00.m9095k(iArr, mi1Var.f22259a)) {
                if (mi1Var.f22259a == 100) {
                    int i3 = i + 2;
                    if (i3 < size && ((mi1) list.get(i3)).f22259a == 1000) {
                        break;
                    } else {
                        xb1.m12025E0(arrayList);
                    }
                } else {
                    arrayList.add(mi1Var);
                }
            }
            i = i2;
        }
        int size2 = arrayList.size();
        StackTraceElement[] stackTraceElementArr = new StackTraceElement[size2];
        for (int i4 = 0; i4 < size2; i4++) {
            stackTraceElementArr[i4] = new StackTraceElement("$$compose", ov6.m8185m(((mi1) arrayList.get(i4)).f22259a, "m$"), "SourceFile", 1);
        }
        setStackTrace(stackTraceElementArr);
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        li1 li1Var = this.f13826i;
        if (!li1Var.f19787b) {
            return "Composition stack when thrown:";
        }
        StringBuilder sb = new StringBuilder("Composition stack when thrown:\n");
        bp4 bp4VarM13037p = zl5.m13037p();
        List list = li1Var.f19786a;
        list.getClass();
        z05 z05Var = new z05(list);
        int iMo34a = z05Var.mo34a();
        for (int i = 0; i < iMo34a; i++) {
            ((mi1) z05Var.get(i)).getClass();
        }
        bp4 bp4VarM13034m = zl5.m13034m(bp4VarM13037p);
        bp4VarM13034m.getClass();
        z05 z05Var2 = new z05(bp4VarM13034m);
        int iMo34a2 = z05Var2.mo34a();
        for (int i2 = 0; i2 < iMo34a2; i2++) {
            String str = (String) z05Var2.get(i2);
            sb.append("\tat ");
            sb.append(str);
            sb.append('\n');
        }
        return sb.toString();
    }
}
