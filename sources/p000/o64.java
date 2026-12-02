package p000;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class o64 extends ku2 {
    /* JADX INFO: renamed from: O */
    public static ArrayList m7801O(hz5 hz5Var, boolean z) {
        File file = hz5Var.toFile();
        String[] list = file.list();
        if (list == null) {
            if (z) {
                if (!file.exists()) {
                    bf2.m1143n(hz5Var, "no such file: ");
                    return null;
                }
                px7.m8570g(hz5Var, "failed to list ");
            }
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            str.getClass();
            arrayList.add(hz5Var.m4804e(str));
        }
        ac1.m223W(arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: P */
    public final n64 m7802P(hz5 hz5Var) throws IOException {
        if (!m6397u(hz5Var)) {
            return new n64(true, new RandomAccessFile(hz5Var.toFile(), "rw"));
        }
        throw new IOException(hz5Var + " already exists.");
    }

    @Override // p000.ku2
    /* JADX INFO: renamed from: j */
    public final void mo3979j(hz5 hz5Var, boolean z) throws IOException {
        hz5Var.getClass();
        if (hz5Var.toFile().mkdir()) {
            return;
        }
        au2 au2VarMo3974B = mo3974B(hz5Var);
        if (au2VarMo3974B == null || !au2VarMo3974B.f1680c) {
            px7.m8570g(hz5Var, "failed to create directory: ");
        } else if (z) {
            throw new IOException(hz5Var + " already exists.");
        }
    }

    public String toString() {
        return "JvmSystemFileSystem";
    }

    @Override // p000.ku2
    /* JADX INFO: renamed from: y */
    public final List mo5839y(hz5 hz5Var) {
        hz5Var.getClass();
        return m7801O(hz5Var, false);
    }
}
