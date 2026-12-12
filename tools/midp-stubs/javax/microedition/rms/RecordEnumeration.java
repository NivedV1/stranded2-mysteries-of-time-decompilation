package javax.microedition.rms;

public interface RecordEnumeration {
    int numRecords();
    byte[] nextRecord() throws RecordStoreException;
    int nextRecordId() throws RecordStoreException;
    void reset();
    void destroy();
    boolean isKeptUpdated();
    void keepUpdated(boolean keepUpdated);
}
