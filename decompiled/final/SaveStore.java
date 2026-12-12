/*
 * Decompiled with CFR 0.152.
 */
import javax.microedition.rms.InvalidRecordIDException;
import javax.microedition.rms.RecordStore;

public final class SaveStore {
    private static String java_lang_String_a(int n2) {
        return String.valueOf((Object)"stranded2") + "_" + String.valueOf((int)n2);
    }

    public static void a() {
        try {
            RecordStore.deleteRecordStore((String)SaveStore.java_lang_String_a((int)0));
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    public static boolean boolean_a(int n2) {
        RecordStore recordStore = null;
        int n3 = 0;
        try {
            recordStore = RecordStore.openRecordStore((String)SaveStore.java_lang_String_a((int)n2), (boolean)false);
            n3 = recordStore.getNumRecords();
        }
        catch (Exception exception) {}
        SaveStore.a(recordStore);
        return n3 != 0;
    }

    public static byte[] a(int n2, int n3) {
        RecordStore recordStore = null;
        byte[] byArray = null;
        try {
            recordStore = RecordStore.openRecordStore((String)SaveStore.java_lang_String_a((int)n2), (boolean)false);
            byArray = recordStore.getRecord((int)1);
        }
        catch (Exception exception) {}
        SaveStore.a(recordStore);
        return byArray;
    }

    public static boolean a(int n2, int n3, byte[] byArray) {
        n3 = 0;
        RecordStore recordStore = null;
        String string = SaveStore.java_lang_String_a((int)n2);
        try {
            try {
                try {
                    recordStore = RecordStore.openRecordStore((String)string, (boolean)false);
                }
                catch (Exception exception) {
                    SaveStore.a(null);
                    recordStore = RecordStore.openRecordStore((String)string, (boolean)true);
                }
                recordStore.setRecord((int)1, (byte[])byArray, (int)0, (int)byArray.length);
                n3 = 1;
            }
            catch (InvalidRecordIDException invalidRecordIDException) {
                recordStore.addRecord((byte[])byArray, (int)0, (int)byArray.length);
                n3 = 1;
            }
        }
        catch (Exception exception) {}
        SaveStore.a(recordStore);
        return n3 != 0;
    }

    private static void a(RecordStore recordStore) {
        if (recordStore != null) {
            try {
                recordStore.closeRecordStore();
                return;
            }
            catch (Exception exception) {}
        }
    }
}

