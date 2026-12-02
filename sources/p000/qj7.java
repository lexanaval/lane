package p000;

import android.R;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.CompletionInfo;
import android.view.inputmethod.CorrectionInfo;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.ExtractedTextRequest;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputContentInfo;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class qj7 implements InputConnection {

    /* JADX INFO: renamed from: a */
    public final vk1 f28899a;

    /* JADX INFO: renamed from: b */
    public final boolean f28900b;

    /* JADX INFO: renamed from: c */
    public int f28901c;

    /* JADX INFO: renamed from: d */
    public bw8 f28902d;

    /* JADX INFO: renamed from: e */
    public int f28903e;

    /* JADX INFO: renamed from: f */
    public boolean f28904f;

    /* JADX INFO: renamed from: g */
    public final ArrayList f28905g = new ArrayList();

    /* JADX INFO: renamed from: h */
    public boolean f28906h = true;

    public qj7(bw8 bw8Var, vk1 vk1Var, boolean z) {
        this.f28899a = vk1Var;
        this.f28900b = z;
        this.f28902d = bw8Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m8735a(ql2 ql2Var) {
        this.f28901c++;
        try {
            this.f28905g.add(ql2Var);
        } finally {
            m8736b();
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m8736b() {
        int i = this.f28901c - 1;
        this.f28901c = i;
        if (i == 0) {
            ArrayList arrayList = this.f28905g;
            if (!arrayList.isEmpty()) {
                ((kw8) this.f28899a.f37208i).f18660e.mo37c(new ArrayList(arrayList));
                arrayList.clear();
            }
        }
        return this.f28901c > 0;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean beginBatchEdit() {
        boolean z = this.f28906h;
        if (!z) {
            return z;
        }
        this.f28901c++;
        return true;
    }

    /* JADX INFO: renamed from: c */
    public final void m8737c(int i) {
        sendKeyEvent(new KeyEvent(0, i));
        sendKeyEvent(new KeyEvent(1, i));
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean clearMetaKeyStates(int i) {
        boolean z = this.f28906h;
        if (z) {
            return false;
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final void closeConnection() {
        this.f28905g.clear();
        this.f28901c = 0;
        this.f28906h = false;
        ArrayList arrayList = ((kw8) this.f28899a.f37208i).f18664i;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (z14.m12812k(((WeakReference) arrayList.get(i)).get(), this)) {
                arrayList.remove(i);
                return;
            }
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCompletion(CompletionInfo completionInfo) {
        boolean z = this.f28906h;
        if (z) {
            return false;
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
        boolean z = this.f28906h;
        if (z) {
            return false;
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCorrection(CorrectionInfo correctionInfo) {
        boolean z = this.f28906h;
        return z ? this.f28900b : z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitText(CharSequence charSequence, int i) {
        boolean z = this.f28906h;
        if (z) {
            m8735a(new pe1(i, String.valueOf(charSequence)));
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int i, int i2) {
        boolean z = this.f28906h;
        if (!z) {
            return z;
        }
        m8735a(new z32(i, i2));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(int i, int i2) {
        boolean z = this.f28906h;
        if (!z) {
            return z;
        }
        m8735a(new a42(i, i2));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean endBatchEdit() {
        return m8736b();
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean finishComposingText() {
        boolean z = this.f28906h;
        if (!z) {
            return z;
        }
        m8735a(new dv2());
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final int getCursorCapsMode(int i) {
        bw8 bw8Var = this.f28902d;
        return TextUtils.getCapsMode(bw8Var.f3361a.f32825j, dx8.m2614g(bw8Var.f3362b), i);
    }

    @Override // android.view.inputmethod.InputConnection
    public final ExtractedText getExtractedText(ExtractedTextRequest extractedTextRequest, int i) {
        boolean z = (i & 1) != 0;
        this.f28904f = z;
        if (z) {
            this.f28903e = extractedTextRequest != null ? extractedTextRequest.token : 0;
        }
        return ld0.m6745O(this.f28902d);
    }

    @Override // android.view.inputmethod.InputConnection
    public final Handler getHandler() {
        return null;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getSelectedText(int i) {
        if (dx8.m2611d(this.f28902d.f3362b)) {
            return null;
        }
        return f95.m3345m(this.f28902d).f32825j;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextAfterCursor(int i, int i2) {
        return f95.m3347o(this.f28902d, i).f32825j;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextBeforeCursor(int i, int i2) {
        return f95.m3348p(this.f28902d, i).f32825j;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performContextMenuAction(int i) {
        boolean z = this.f28906h;
        if (z) {
            z = false;
            switch (i) {
                case R.id.selectAll:
                    m8735a(new n68(0, this.f28902d.f3361a.f32825j.length()));
                    break;
                case R.id.cut:
                    m8737c(277);
                    return false;
                case R.id.copy:
                    m8737c(278);
                    return false;
                case R.id.paste:
                    m8737c(279);
                    return false;
                default:
                    return false;
            }
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performEditorAction(int i) {
        int i2;
        boolean z = this.f28906h;
        if (z) {
            z = true;
            if (i != 0) {
                switch (i) {
                    case 2:
                        i2 = 2;
                        break;
                    case 3:
                        i2 = 3;
                        break;
                    case 4:
                        i2 = 4;
                        break;
                    case pv6.STRING_FIELD_NUMBER /* 5 */:
                        i2 = 6;
                        break;
                    case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                        i2 = 7;
                        break;
                    case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                        i2 = 5;
                        break;
                    default:
                        Log.w("RecordingIC", "IME sends unsupported Editor Action: " + i);
                        i2 = 1;
                        break;
                }
            } else {
                i2 = 1;
            }
            ((kw8) this.f28899a.f37208i).f18661f.mo37c(new tr3(i2));
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performPrivateCommand(String str, Bundle bundle) {
        boolean z = this.f28906h;
        if (z) {
            return true;
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean reportFullscreenMode(boolean z) {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0065 A[Catch: all -> 0x0072, TryCatch #0 {, blocks: (B:44:0x005b, B:46:0x0065, B:48:0x006b, B:49:0x006e), top: B:56:0x005b }] */
    /* JADX WARN: Code duplicated, block: B:48:0x006b A[Catch: all -> 0x0072, TryCatch #0 {, blocks: (B:44:0x005b, B:46:0x0065, B:48:0x006b, B:49:0x006e), top: B:56:0x005b }] */
    /* JADX WARN: Code duplicated, block: B:56:0x005b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // android.view.inputmethod.InputConnection
    public final boolean requestCursorUpdates(int i) {
        boolean z;
        boolean z2;
        boolean z3;
        eu1 eu1Var;
        boolean z4 = this.f28906h;
        if (!z4) {
            return z4;
        }
        boolean z5 = false;
        boolean z6 = (i & 1) != 0;
        boolean z7 = (i & 2) != 0;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 33) {
            z2 = (i & 16) != 0;
            z3 = (i & 8) != 0;
            boolean z8 = (i & 4) != 0;
            if (i2 >= 34 && (i & 32) != 0) {
                z5 = true;
            }
            if (z2 || z3 || z8 || z5) {
                z = z5;
                z5 = z8;
            } else {
                if (i2 >= 34) {
                    z = true;
                    z5 = true;
                } else {
                    z = z5;
                    z5 = true;
                }
                z2 = z5;
            }
            eu1Var = ((kw8) this.f28899a.f37208i).f18667l;
            synchronized (eu1Var.f8388c) {
                eu1Var.f8391f = z2;
                eu1Var.f8392g = z3;
                eu1Var.f8393h = z5;
                eu1Var.f8394i = z;
                if (z6) {
                    eu1Var.f8390e = true;
                    if (eu1Var.f8395j != null) {
                        eu1Var.m3167a();
                    }
                }
                eu1Var.f8389d = z7;
            }
            return true;
        }
        z = false;
        z2 = true;
        z3 = z2;
        eu1Var = ((kw8) this.f28899a.f37208i).f18667l;
        synchronized (eu1Var.f8388c) {
            eu1Var.f8391f = z2;
            eu1Var.f8392g = z3;
            eu1Var.f8393h = z5;
            eu1Var.f8394i = z;
            if (z6) {
                eu1Var.f8390e = true;
                if (eu1Var.f8395j != null) {
                    eu1Var.m3167a();
                }
            }
            eu1Var.f8389d = z7;
            return true;
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean sendKeyEvent(KeyEvent keyEvent) {
        boolean z = this.f28906h;
        if (!z) {
            return z;
        }
        ((BaseInputConnection) ((kw8) this.f28899a.f37208i).f18665j.getValue()).sendKeyEvent(keyEvent);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingRegion(int i, int i2) {
        boolean z = this.f28906h;
        if (z) {
            m8735a(new f68(i, i2));
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingText(CharSequence charSequence, int i) {
        boolean z = this.f28906h;
        if (z) {
            m8735a(new g68(i, String.valueOf(charSequence)));
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setSelection(int i, int i2) {
        boolean z = this.f28906h;
        if (!z) {
            return z;
        }
        m8735a(new n68(i, i2));
        return true;
    }
}
