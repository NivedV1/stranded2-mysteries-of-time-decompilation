package javax.microedition.rms;

public class RecordStore {
    public static RecordStore openRecordStore(String name, boolean create)
            throws RecordStoreException { return null; }
    public static void deleteRecordStore(String name) throws RecordStoreException {}

    public int addRecord(byte[] data, int offset, int numBytes)
            throws RecordStoreException { return 0; }
    public void setRecord(int id, byte[] data, int offset, int numBytes)
            throws RecordStoreException {}
    public byte[] getRecord(int id) throws RecordStoreException { return null; }
    public int getRecord(int id, byte[] buf, int offset)
            throws RecordStoreException { return 0; }
    public int getRecordSize(int id) throws RecordStoreException { return 0; }
    public void deleteRecord(int id) throws RecordStoreException {}
    public int getNumRecords() throws RecordStoreException { return 0; }
    public int getNextRecordID() throws RecordStoreException { return 0; }
    public String getName() throws RecordStoreException { return null; }
    public void closeRecordStore() throws RecordStoreException {}
    public RecordEnumeration enumerateRecords(RecordFilter filter,
            RecordComparator comparator, boolean keepUpdated)
            throws RecordStoreException { return null; }
}
