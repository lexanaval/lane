package p000;

import android.text.Editable;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class bn2 extends InputConnectionWrapper {

    /* JADX INFO: renamed from: a */
    public final AbstractC0591px f2961a;

    /* JADX INFO: renamed from: b */
    public final C0431ll f2962b;

    public bn2(AbstractC0591px abstractC0591px, InputConnection inputConnection, EditorInfo editorInfo) {
        C0431ll c0431ll = new C0431ll((byte) 13);
        super(inputConnection, false);
        this.f2961a = abstractC0591px;
        this.f2962b = c0431ll;
        if (vm2.m11069d()) {
            vm2.m11068a().m11076i(editorInfo);
        }
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int i, int i2) {
        Editable editableText = this.f2961a.getEditableText();
        this.f2962b.getClass();
        return oa1.m7882F(this, editableText, i, i2, false) || super.deleteSurroundingText(i, i2);
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(int i, int i2) {
        Editable editableText = this.f2961a.getEditableText();
        this.f2962b.getClass();
        return oa1.m7882F(this, editableText, i, i2, true) || super.deleteSurroundingTextInCodePoints(i, i2);
    }
}
