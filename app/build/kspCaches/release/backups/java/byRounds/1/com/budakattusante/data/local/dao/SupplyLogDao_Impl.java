package com.budakattusante.data.local.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.budakattusante.data.local.entities.SupplyLogEntity;
import java.lang.Class;
import java.lang.Double;
import java.lang.Exception;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class SupplyLogDao_Impl implements SupplyLogDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<SupplyLogEntity> __insertionAdapterOfSupplyLogEntity;

  private final EntityDeletionOrUpdateAdapter<SupplyLogEntity> __updateAdapterOfSupplyLogEntity;

  private final SharedSQLiteStatement __preparedStmtOfUpdateQuantity;

  private final SharedSQLiteStatement __preparedStmtOfMarkSynced;

  private final SharedSQLiteStatement __preparedStmtOfUpdatePaymentStatus;

  private final SharedSQLiteStatement __preparedStmtOfDeleteLogById;

  public SupplyLogDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfSupplyLogEntity = new EntityInsertionAdapter<SupplyLogEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `supply_logs` (`id`,`productId`,`productName`,`familyId`,`familyName`,`familyVillage`,`quantitySupplied`,`unit`,`pricePerUnit`,`totalPaid`,`paymentStatus`,`batchNumber`,`harvestDate`,`cooperativeId`,`isSynced`,`notes`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final SupplyLogEntity entity) {
        statement.bindString(1, entity.getId());
        statement.bindString(2, entity.getProductId());
        statement.bindString(3, entity.getProductName());
        statement.bindString(4, entity.getFamilyId());
        statement.bindString(5, entity.getFamilyName());
        statement.bindString(6, entity.getFamilyVillage());
        statement.bindDouble(7, entity.getQuantitySupplied());
        statement.bindString(8, entity.getUnit());
        statement.bindDouble(9, entity.getPricePerUnit());
        statement.bindDouble(10, entity.getTotalPaid());
        statement.bindString(11, entity.getPaymentStatus());
        statement.bindString(12, entity.getBatchNumber());
        statement.bindLong(13, entity.getHarvestDate());
        statement.bindString(14, entity.getCooperativeId());
        final int _tmp = entity.isSynced() ? 1 : 0;
        statement.bindLong(15, _tmp);
        statement.bindString(16, entity.getNotes());
      }
    };
    this.__updateAdapterOfSupplyLogEntity = new EntityDeletionOrUpdateAdapter<SupplyLogEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `supply_logs` SET `id` = ?,`productId` = ?,`productName` = ?,`familyId` = ?,`familyName` = ?,`familyVillage` = ?,`quantitySupplied` = ?,`unit` = ?,`pricePerUnit` = ?,`totalPaid` = ?,`paymentStatus` = ?,`batchNumber` = ?,`harvestDate` = ?,`cooperativeId` = ?,`isSynced` = ?,`notes` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final SupplyLogEntity entity) {
        statement.bindString(1, entity.getId());
        statement.bindString(2, entity.getProductId());
        statement.bindString(3, entity.getProductName());
        statement.bindString(4, entity.getFamilyId());
        statement.bindString(5, entity.getFamilyName());
        statement.bindString(6, entity.getFamilyVillage());
        statement.bindDouble(7, entity.getQuantitySupplied());
        statement.bindString(8, entity.getUnit());
        statement.bindDouble(9, entity.getPricePerUnit());
        statement.bindDouble(10, entity.getTotalPaid());
        statement.bindString(11, entity.getPaymentStatus());
        statement.bindString(12, entity.getBatchNumber());
        statement.bindLong(13, entity.getHarvestDate());
        statement.bindString(14, entity.getCooperativeId());
        final int _tmp = entity.isSynced() ? 1 : 0;
        statement.bindLong(15, _tmp);
        statement.bindString(16, entity.getNotes());
        statement.bindString(17, entity.getId());
      }
    };
    this.__preparedStmtOfUpdateQuantity = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE supply_logs SET quantitySupplied = ? WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfMarkSynced = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE supply_logs SET isSynced = 1 WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfUpdatePaymentStatus = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE supply_logs SET paymentStatus = ? WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteLogById = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM supply_logs WHERE id = ?";
        return _query;
      }
    };
  }

  @Override
  public Object insertLog(final SupplyLogEntity log, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfSupplyLogEntity.insert(log);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object insertAll(final List<SupplyLogEntity> logs,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfSupplyLogEntity.insert(logs);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateLog(final SupplyLogEntity log, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfSupplyLogEntity.handle(log);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateQuantity(final String logId, final double newQty,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateQuantity.acquire();
        int _argIndex = 1;
        _stmt.bindDouble(_argIndex, newQty);
        _argIndex = 2;
        _stmt.bindString(_argIndex, logId);
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfUpdateQuantity.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object markSynced(final String id, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfMarkSynced.acquire();
        int _argIndex = 1;
        _stmt.bindString(_argIndex, id);
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfMarkSynced.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object updatePaymentStatus(final String logId, final String status,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfUpdatePaymentStatus.acquire();
        int _argIndex = 1;
        _stmt.bindString(_argIndex, status);
        _argIndex = 2;
        _stmt.bindString(_argIndex, logId);
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfUpdatePaymentStatus.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteLogById(final String logId, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteLogById.acquire();
        int _argIndex = 1;
        _stmt.bindString(_argIndex, logId);
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfDeleteLogById.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<SupplyLogEntity>> getAllLogs() {
    final String _sql = "SELECT * FROM supply_logs ORDER BY harvestDate DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"supply_logs"}, new Callable<List<SupplyLogEntity>>() {
      @Override
      @NonNull
      public List<SupplyLogEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfProductId = CursorUtil.getColumnIndexOrThrow(_cursor, "productId");
          final int _cursorIndexOfProductName = CursorUtil.getColumnIndexOrThrow(_cursor, "productName");
          final int _cursorIndexOfFamilyId = CursorUtil.getColumnIndexOrThrow(_cursor, "familyId");
          final int _cursorIndexOfFamilyName = CursorUtil.getColumnIndexOrThrow(_cursor, "familyName");
          final int _cursorIndexOfFamilyVillage = CursorUtil.getColumnIndexOrThrow(_cursor, "familyVillage");
          final int _cursorIndexOfQuantitySupplied = CursorUtil.getColumnIndexOrThrow(_cursor, "quantitySupplied");
          final int _cursorIndexOfUnit = CursorUtil.getColumnIndexOrThrow(_cursor, "unit");
          final int _cursorIndexOfPricePerUnit = CursorUtil.getColumnIndexOrThrow(_cursor, "pricePerUnit");
          final int _cursorIndexOfTotalPaid = CursorUtil.getColumnIndexOrThrow(_cursor, "totalPaid");
          final int _cursorIndexOfPaymentStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "paymentStatus");
          final int _cursorIndexOfBatchNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "batchNumber");
          final int _cursorIndexOfHarvestDate = CursorUtil.getColumnIndexOrThrow(_cursor, "harvestDate");
          final int _cursorIndexOfCooperativeId = CursorUtil.getColumnIndexOrThrow(_cursor, "cooperativeId");
          final int _cursorIndexOfIsSynced = CursorUtil.getColumnIndexOrThrow(_cursor, "isSynced");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final List<SupplyLogEntity> _result = new ArrayList<SupplyLogEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final SupplyLogEntity _item;
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final String _tmpProductId;
            _tmpProductId = _cursor.getString(_cursorIndexOfProductId);
            final String _tmpProductName;
            _tmpProductName = _cursor.getString(_cursorIndexOfProductName);
            final String _tmpFamilyId;
            _tmpFamilyId = _cursor.getString(_cursorIndexOfFamilyId);
            final String _tmpFamilyName;
            _tmpFamilyName = _cursor.getString(_cursorIndexOfFamilyName);
            final String _tmpFamilyVillage;
            _tmpFamilyVillage = _cursor.getString(_cursorIndexOfFamilyVillage);
            final double _tmpQuantitySupplied;
            _tmpQuantitySupplied = _cursor.getDouble(_cursorIndexOfQuantitySupplied);
            final String _tmpUnit;
            _tmpUnit = _cursor.getString(_cursorIndexOfUnit);
            final double _tmpPricePerUnit;
            _tmpPricePerUnit = _cursor.getDouble(_cursorIndexOfPricePerUnit);
            final double _tmpTotalPaid;
            _tmpTotalPaid = _cursor.getDouble(_cursorIndexOfTotalPaid);
            final String _tmpPaymentStatus;
            _tmpPaymentStatus = _cursor.getString(_cursorIndexOfPaymentStatus);
            final String _tmpBatchNumber;
            _tmpBatchNumber = _cursor.getString(_cursorIndexOfBatchNumber);
            final long _tmpHarvestDate;
            _tmpHarvestDate = _cursor.getLong(_cursorIndexOfHarvestDate);
            final String _tmpCooperativeId;
            _tmpCooperativeId = _cursor.getString(_cursorIndexOfCooperativeId);
            final boolean _tmpIsSynced;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsSynced);
            _tmpIsSynced = _tmp != 0;
            final String _tmpNotes;
            _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            _item = new SupplyLogEntity(_tmpId,_tmpProductId,_tmpProductName,_tmpFamilyId,_tmpFamilyName,_tmpFamilyVillage,_tmpQuantitySupplied,_tmpUnit,_tmpPricePerUnit,_tmpTotalPaid,_tmpPaymentStatus,_tmpBatchNumber,_tmpHarvestDate,_tmpCooperativeId,_tmpIsSynced,_tmpNotes);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Object getLogsByProductNameOnce(final String productName,
      final Continuation<? super List<SupplyLogEntity>> $completion) {
    final String _sql = "SELECT * FROM supply_logs WHERE productName = ? AND quantitySupplied > 0 ORDER BY harvestDate ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, productName);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<SupplyLogEntity>>() {
      @Override
      @NonNull
      public List<SupplyLogEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfProductId = CursorUtil.getColumnIndexOrThrow(_cursor, "productId");
          final int _cursorIndexOfProductName = CursorUtil.getColumnIndexOrThrow(_cursor, "productName");
          final int _cursorIndexOfFamilyId = CursorUtil.getColumnIndexOrThrow(_cursor, "familyId");
          final int _cursorIndexOfFamilyName = CursorUtil.getColumnIndexOrThrow(_cursor, "familyName");
          final int _cursorIndexOfFamilyVillage = CursorUtil.getColumnIndexOrThrow(_cursor, "familyVillage");
          final int _cursorIndexOfQuantitySupplied = CursorUtil.getColumnIndexOrThrow(_cursor, "quantitySupplied");
          final int _cursorIndexOfUnit = CursorUtil.getColumnIndexOrThrow(_cursor, "unit");
          final int _cursorIndexOfPricePerUnit = CursorUtil.getColumnIndexOrThrow(_cursor, "pricePerUnit");
          final int _cursorIndexOfTotalPaid = CursorUtil.getColumnIndexOrThrow(_cursor, "totalPaid");
          final int _cursorIndexOfPaymentStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "paymentStatus");
          final int _cursorIndexOfBatchNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "batchNumber");
          final int _cursorIndexOfHarvestDate = CursorUtil.getColumnIndexOrThrow(_cursor, "harvestDate");
          final int _cursorIndexOfCooperativeId = CursorUtil.getColumnIndexOrThrow(_cursor, "cooperativeId");
          final int _cursorIndexOfIsSynced = CursorUtil.getColumnIndexOrThrow(_cursor, "isSynced");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final List<SupplyLogEntity> _result = new ArrayList<SupplyLogEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final SupplyLogEntity _item;
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final String _tmpProductId;
            _tmpProductId = _cursor.getString(_cursorIndexOfProductId);
            final String _tmpProductName;
            _tmpProductName = _cursor.getString(_cursorIndexOfProductName);
            final String _tmpFamilyId;
            _tmpFamilyId = _cursor.getString(_cursorIndexOfFamilyId);
            final String _tmpFamilyName;
            _tmpFamilyName = _cursor.getString(_cursorIndexOfFamilyName);
            final String _tmpFamilyVillage;
            _tmpFamilyVillage = _cursor.getString(_cursorIndexOfFamilyVillage);
            final double _tmpQuantitySupplied;
            _tmpQuantitySupplied = _cursor.getDouble(_cursorIndexOfQuantitySupplied);
            final String _tmpUnit;
            _tmpUnit = _cursor.getString(_cursorIndexOfUnit);
            final double _tmpPricePerUnit;
            _tmpPricePerUnit = _cursor.getDouble(_cursorIndexOfPricePerUnit);
            final double _tmpTotalPaid;
            _tmpTotalPaid = _cursor.getDouble(_cursorIndexOfTotalPaid);
            final String _tmpPaymentStatus;
            _tmpPaymentStatus = _cursor.getString(_cursorIndexOfPaymentStatus);
            final String _tmpBatchNumber;
            _tmpBatchNumber = _cursor.getString(_cursorIndexOfBatchNumber);
            final long _tmpHarvestDate;
            _tmpHarvestDate = _cursor.getLong(_cursorIndexOfHarvestDate);
            final String _tmpCooperativeId;
            _tmpCooperativeId = _cursor.getString(_cursorIndexOfCooperativeId);
            final boolean _tmpIsSynced;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsSynced);
            _tmpIsSynced = _tmp != 0;
            final String _tmpNotes;
            _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            _item = new SupplyLogEntity(_tmpId,_tmpProductId,_tmpProductName,_tmpFamilyId,_tmpFamilyName,_tmpFamilyVillage,_tmpQuantitySupplied,_tmpUnit,_tmpPricePerUnit,_tmpTotalPaid,_tmpPaymentStatus,_tmpBatchNumber,_tmpHarvestDate,_tmpCooperativeId,_tmpIsSynced,_tmpNotes);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public Object getAllLogsOnce(final Continuation<? super List<SupplyLogEntity>> $completion) {
    final String _sql = "SELECT * FROM supply_logs";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<SupplyLogEntity>>() {
      @Override
      @NonNull
      public List<SupplyLogEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfProductId = CursorUtil.getColumnIndexOrThrow(_cursor, "productId");
          final int _cursorIndexOfProductName = CursorUtil.getColumnIndexOrThrow(_cursor, "productName");
          final int _cursorIndexOfFamilyId = CursorUtil.getColumnIndexOrThrow(_cursor, "familyId");
          final int _cursorIndexOfFamilyName = CursorUtil.getColumnIndexOrThrow(_cursor, "familyName");
          final int _cursorIndexOfFamilyVillage = CursorUtil.getColumnIndexOrThrow(_cursor, "familyVillage");
          final int _cursorIndexOfQuantitySupplied = CursorUtil.getColumnIndexOrThrow(_cursor, "quantitySupplied");
          final int _cursorIndexOfUnit = CursorUtil.getColumnIndexOrThrow(_cursor, "unit");
          final int _cursorIndexOfPricePerUnit = CursorUtil.getColumnIndexOrThrow(_cursor, "pricePerUnit");
          final int _cursorIndexOfTotalPaid = CursorUtil.getColumnIndexOrThrow(_cursor, "totalPaid");
          final int _cursorIndexOfPaymentStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "paymentStatus");
          final int _cursorIndexOfBatchNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "batchNumber");
          final int _cursorIndexOfHarvestDate = CursorUtil.getColumnIndexOrThrow(_cursor, "harvestDate");
          final int _cursorIndexOfCooperativeId = CursorUtil.getColumnIndexOrThrow(_cursor, "cooperativeId");
          final int _cursorIndexOfIsSynced = CursorUtil.getColumnIndexOrThrow(_cursor, "isSynced");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final List<SupplyLogEntity> _result = new ArrayList<SupplyLogEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final SupplyLogEntity _item;
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final String _tmpProductId;
            _tmpProductId = _cursor.getString(_cursorIndexOfProductId);
            final String _tmpProductName;
            _tmpProductName = _cursor.getString(_cursorIndexOfProductName);
            final String _tmpFamilyId;
            _tmpFamilyId = _cursor.getString(_cursorIndexOfFamilyId);
            final String _tmpFamilyName;
            _tmpFamilyName = _cursor.getString(_cursorIndexOfFamilyName);
            final String _tmpFamilyVillage;
            _tmpFamilyVillage = _cursor.getString(_cursorIndexOfFamilyVillage);
            final double _tmpQuantitySupplied;
            _tmpQuantitySupplied = _cursor.getDouble(_cursorIndexOfQuantitySupplied);
            final String _tmpUnit;
            _tmpUnit = _cursor.getString(_cursorIndexOfUnit);
            final double _tmpPricePerUnit;
            _tmpPricePerUnit = _cursor.getDouble(_cursorIndexOfPricePerUnit);
            final double _tmpTotalPaid;
            _tmpTotalPaid = _cursor.getDouble(_cursorIndexOfTotalPaid);
            final String _tmpPaymentStatus;
            _tmpPaymentStatus = _cursor.getString(_cursorIndexOfPaymentStatus);
            final String _tmpBatchNumber;
            _tmpBatchNumber = _cursor.getString(_cursorIndexOfBatchNumber);
            final long _tmpHarvestDate;
            _tmpHarvestDate = _cursor.getLong(_cursorIndexOfHarvestDate);
            final String _tmpCooperativeId;
            _tmpCooperativeId = _cursor.getString(_cursorIndexOfCooperativeId);
            final boolean _tmpIsSynced;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsSynced);
            _tmpIsSynced = _tmp != 0;
            final String _tmpNotes;
            _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            _item = new SupplyLogEntity(_tmpId,_tmpProductId,_tmpProductName,_tmpFamilyId,_tmpFamilyName,_tmpFamilyVillage,_tmpQuantitySupplied,_tmpUnit,_tmpPricePerUnit,_tmpTotalPaid,_tmpPaymentStatus,_tmpBatchNumber,_tmpHarvestDate,_tmpCooperativeId,_tmpIsSynced,_tmpNotes);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<SupplyLogEntity>> getLogsByProduct(final String productId) {
    final String _sql = "SELECT * FROM supply_logs WHERE productId = ? ORDER BY harvestDate DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, productId);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"supply_logs"}, new Callable<List<SupplyLogEntity>>() {
      @Override
      @NonNull
      public List<SupplyLogEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfProductId = CursorUtil.getColumnIndexOrThrow(_cursor, "productId");
          final int _cursorIndexOfProductName = CursorUtil.getColumnIndexOrThrow(_cursor, "productName");
          final int _cursorIndexOfFamilyId = CursorUtil.getColumnIndexOrThrow(_cursor, "familyId");
          final int _cursorIndexOfFamilyName = CursorUtil.getColumnIndexOrThrow(_cursor, "familyName");
          final int _cursorIndexOfFamilyVillage = CursorUtil.getColumnIndexOrThrow(_cursor, "familyVillage");
          final int _cursorIndexOfQuantitySupplied = CursorUtil.getColumnIndexOrThrow(_cursor, "quantitySupplied");
          final int _cursorIndexOfUnit = CursorUtil.getColumnIndexOrThrow(_cursor, "unit");
          final int _cursorIndexOfPricePerUnit = CursorUtil.getColumnIndexOrThrow(_cursor, "pricePerUnit");
          final int _cursorIndexOfTotalPaid = CursorUtil.getColumnIndexOrThrow(_cursor, "totalPaid");
          final int _cursorIndexOfPaymentStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "paymentStatus");
          final int _cursorIndexOfBatchNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "batchNumber");
          final int _cursorIndexOfHarvestDate = CursorUtil.getColumnIndexOrThrow(_cursor, "harvestDate");
          final int _cursorIndexOfCooperativeId = CursorUtil.getColumnIndexOrThrow(_cursor, "cooperativeId");
          final int _cursorIndexOfIsSynced = CursorUtil.getColumnIndexOrThrow(_cursor, "isSynced");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final List<SupplyLogEntity> _result = new ArrayList<SupplyLogEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final SupplyLogEntity _item;
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final String _tmpProductId;
            _tmpProductId = _cursor.getString(_cursorIndexOfProductId);
            final String _tmpProductName;
            _tmpProductName = _cursor.getString(_cursorIndexOfProductName);
            final String _tmpFamilyId;
            _tmpFamilyId = _cursor.getString(_cursorIndexOfFamilyId);
            final String _tmpFamilyName;
            _tmpFamilyName = _cursor.getString(_cursorIndexOfFamilyName);
            final String _tmpFamilyVillage;
            _tmpFamilyVillage = _cursor.getString(_cursorIndexOfFamilyVillage);
            final double _tmpQuantitySupplied;
            _tmpQuantitySupplied = _cursor.getDouble(_cursorIndexOfQuantitySupplied);
            final String _tmpUnit;
            _tmpUnit = _cursor.getString(_cursorIndexOfUnit);
            final double _tmpPricePerUnit;
            _tmpPricePerUnit = _cursor.getDouble(_cursorIndexOfPricePerUnit);
            final double _tmpTotalPaid;
            _tmpTotalPaid = _cursor.getDouble(_cursorIndexOfTotalPaid);
            final String _tmpPaymentStatus;
            _tmpPaymentStatus = _cursor.getString(_cursorIndexOfPaymentStatus);
            final String _tmpBatchNumber;
            _tmpBatchNumber = _cursor.getString(_cursorIndexOfBatchNumber);
            final long _tmpHarvestDate;
            _tmpHarvestDate = _cursor.getLong(_cursorIndexOfHarvestDate);
            final String _tmpCooperativeId;
            _tmpCooperativeId = _cursor.getString(_cursorIndexOfCooperativeId);
            final boolean _tmpIsSynced;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsSynced);
            _tmpIsSynced = _tmp != 0;
            final String _tmpNotes;
            _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            _item = new SupplyLogEntity(_tmpId,_tmpProductId,_tmpProductName,_tmpFamilyId,_tmpFamilyName,_tmpFamilyVillage,_tmpQuantitySupplied,_tmpUnit,_tmpPricePerUnit,_tmpTotalPaid,_tmpPaymentStatus,_tmpBatchNumber,_tmpHarvestDate,_tmpCooperativeId,_tmpIsSynced,_tmpNotes);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Flow<List<SupplyLogEntity>> getLogsByFamily(final String familyId) {
    final String _sql = "SELECT * FROM supply_logs WHERE familyId = ? ORDER BY harvestDate DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, familyId);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"supply_logs"}, new Callable<List<SupplyLogEntity>>() {
      @Override
      @NonNull
      public List<SupplyLogEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfProductId = CursorUtil.getColumnIndexOrThrow(_cursor, "productId");
          final int _cursorIndexOfProductName = CursorUtil.getColumnIndexOrThrow(_cursor, "productName");
          final int _cursorIndexOfFamilyId = CursorUtil.getColumnIndexOrThrow(_cursor, "familyId");
          final int _cursorIndexOfFamilyName = CursorUtil.getColumnIndexOrThrow(_cursor, "familyName");
          final int _cursorIndexOfFamilyVillage = CursorUtil.getColumnIndexOrThrow(_cursor, "familyVillage");
          final int _cursorIndexOfQuantitySupplied = CursorUtil.getColumnIndexOrThrow(_cursor, "quantitySupplied");
          final int _cursorIndexOfUnit = CursorUtil.getColumnIndexOrThrow(_cursor, "unit");
          final int _cursorIndexOfPricePerUnit = CursorUtil.getColumnIndexOrThrow(_cursor, "pricePerUnit");
          final int _cursorIndexOfTotalPaid = CursorUtil.getColumnIndexOrThrow(_cursor, "totalPaid");
          final int _cursorIndexOfPaymentStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "paymentStatus");
          final int _cursorIndexOfBatchNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "batchNumber");
          final int _cursorIndexOfHarvestDate = CursorUtil.getColumnIndexOrThrow(_cursor, "harvestDate");
          final int _cursorIndexOfCooperativeId = CursorUtil.getColumnIndexOrThrow(_cursor, "cooperativeId");
          final int _cursorIndexOfIsSynced = CursorUtil.getColumnIndexOrThrow(_cursor, "isSynced");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final List<SupplyLogEntity> _result = new ArrayList<SupplyLogEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final SupplyLogEntity _item;
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final String _tmpProductId;
            _tmpProductId = _cursor.getString(_cursorIndexOfProductId);
            final String _tmpProductName;
            _tmpProductName = _cursor.getString(_cursorIndexOfProductName);
            final String _tmpFamilyId;
            _tmpFamilyId = _cursor.getString(_cursorIndexOfFamilyId);
            final String _tmpFamilyName;
            _tmpFamilyName = _cursor.getString(_cursorIndexOfFamilyName);
            final String _tmpFamilyVillage;
            _tmpFamilyVillage = _cursor.getString(_cursorIndexOfFamilyVillage);
            final double _tmpQuantitySupplied;
            _tmpQuantitySupplied = _cursor.getDouble(_cursorIndexOfQuantitySupplied);
            final String _tmpUnit;
            _tmpUnit = _cursor.getString(_cursorIndexOfUnit);
            final double _tmpPricePerUnit;
            _tmpPricePerUnit = _cursor.getDouble(_cursorIndexOfPricePerUnit);
            final double _tmpTotalPaid;
            _tmpTotalPaid = _cursor.getDouble(_cursorIndexOfTotalPaid);
            final String _tmpPaymentStatus;
            _tmpPaymentStatus = _cursor.getString(_cursorIndexOfPaymentStatus);
            final String _tmpBatchNumber;
            _tmpBatchNumber = _cursor.getString(_cursorIndexOfBatchNumber);
            final long _tmpHarvestDate;
            _tmpHarvestDate = _cursor.getLong(_cursorIndexOfHarvestDate);
            final String _tmpCooperativeId;
            _tmpCooperativeId = _cursor.getString(_cursorIndexOfCooperativeId);
            final boolean _tmpIsSynced;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsSynced);
            _tmpIsSynced = _tmp != 0;
            final String _tmpNotes;
            _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            _item = new SupplyLogEntity(_tmpId,_tmpProductId,_tmpProductName,_tmpFamilyId,_tmpFamilyName,_tmpFamilyVillage,_tmpQuantitySupplied,_tmpUnit,_tmpPricePerUnit,_tmpTotalPaid,_tmpPaymentStatus,_tmpBatchNumber,_tmpHarvestDate,_tmpCooperativeId,_tmpIsSynced,_tmpNotes);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Flow<List<SupplyLogEntity>> getLogsByCooperative(final String coopId) {
    final String _sql = "SELECT * FROM supply_logs WHERE cooperativeId = ? ORDER BY harvestDate DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, coopId);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"supply_logs"}, new Callable<List<SupplyLogEntity>>() {
      @Override
      @NonNull
      public List<SupplyLogEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfProductId = CursorUtil.getColumnIndexOrThrow(_cursor, "productId");
          final int _cursorIndexOfProductName = CursorUtil.getColumnIndexOrThrow(_cursor, "productName");
          final int _cursorIndexOfFamilyId = CursorUtil.getColumnIndexOrThrow(_cursor, "familyId");
          final int _cursorIndexOfFamilyName = CursorUtil.getColumnIndexOrThrow(_cursor, "familyName");
          final int _cursorIndexOfFamilyVillage = CursorUtil.getColumnIndexOrThrow(_cursor, "familyVillage");
          final int _cursorIndexOfQuantitySupplied = CursorUtil.getColumnIndexOrThrow(_cursor, "quantitySupplied");
          final int _cursorIndexOfUnit = CursorUtil.getColumnIndexOrThrow(_cursor, "unit");
          final int _cursorIndexOfPricePerUnit = CursorUtil.getColumnIndexOrThrow(_cursor, "pricePerUnit");
          final int _cursorIndexOfTotalPaid = CursorUtil.getColumnIndexOrThrow(_cursor, "totalPaid");
          final int _cursorIndexOfPaymentStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "paymentStatus");
          final int _cursorIndexOfBatchNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "batchNumber");
          final int _cursorIndexOfHarvestDate = CursorUtil.getColumnIndexOrThrow(_cursor, "harvestDate");
          final int _cursorIndexOfCooperativeId = CursorUtil.getColumnIndexOrThrow(_cursor, "cooperativeId");
          final int _cursorIndexOfIsSynced = CursorUtil.getColumnIndexOrThrow(_cursor, "isSynced");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final List<SupplyLogEntity> _result = new ArrayList<SupplyLogEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final SupplyLogEntity _item;
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final String _tmpProductId;
            _tmpProductId = _cursor.getString(_cursorIndexOfProductId);
            final String _tmpProductName;
            _tmpProductName = _cursor.getString(_cursorIndexOfProductName);
            final String _tmpFamilyId;
            _tmpFamilyId = _cursor.getString(_cursorIndexOfFamilyId);
            final String _tmpFamilyName;
            _tmpFamilyName = _cursor.getString(_cursorIndexOfFamilyName);
            final String _tmpFamilyVillage;
            _tmpFamilyVillage = _cursor.getString(_cursorIndexOfFamilyVillage);
            final double _tmpQuantitySupplied;
            _tmpQuantitySupplied = _cursor.getDouble(_cursorIndexOfQuantitySupplied);
            final String _tmpUnit;
            _tmpUnit = _cursor.getString(_cursorIndexOfUnit);
            final double _tmpPricePerUnit;
            _tmpPricePerUnit = _cursor.getDouble(_cursorIndexOfPricePerUnit);
            final double _tmpTotalPaid;
            _tmpTotalPaid = _cursor.getDouble(_cursorIndexOfTotalPaid);
            final String _tmpPaymentStatus;
            _tmpPaymentStatus = _cursor.getString(_cursorIndexOfPaymentStatus);
            final String _tmpBatchNumber;
            _tmpBatchNumber = _cursor.getString(_cursorIndexOfBatchNumber);
            final long _tmpHarvestDate;
            _tmpHarvestDate = _cursor.getLong(_cursorIndexOfHarvestDate);
            final String _tmpCooperativeId;
            _tmpCooperativeId = _cursor.getString(_cursorIndexOfCooperativeId);
            final boolean _tmpIsSynced;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsSynced);
            _tmpIsSynced = _tmp != 0;
            final String _tmpNotes;
            _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            _item = new SupplyLogEntity(_tmpId,_tmpProductId,_tmpProductName,_tmpFamilyId,_tmpFamilyName,_tmpFamilyVillage,_tmpQuantitySupplied,_tmpUnit,_tmpPricePerUnit,_tmpTotalPaid,_tmpPaymentStatus,_tmpBatchNumber,_tmpHarvestDate,_tmpCooperativeId,_tmpIsSynced,_tmpNotes);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Object getUnsyncedLogs(final Continuation<? super List<SupplyLogEntity>> $completion) {
    final String _sql = "SELECT * FROM supply_logs WHERE isSynced = 0";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<SupplyLogEntity>>() {
      @Override
      @NonNull
      public List<SupplyLogEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfProductId = CursorUtil.getColumnIndexOrThrow(_cursor, "productId");
          final int _cursorIndexOfProductName = CursorUtil.getColumnIndexOrThrow(_cursor, "productName");
          final int _cursorIndexOfFamilyId = CursorUtil.getColumnIndexOrThrow(_cursor, "familyId");
          final int _cursorIndexOfFamilyName = CursorUtil.getColumnIndexOrThrow(_cursor, "familyName");
          final int _cursorIndexOfFamilyVillage = CursorUtil.getColumnIndexOrThrow(_cursor, "familyVillage");
          final int _cursorIndexOfQuantitySupplied = CursorUtil.getColumnIndexOrThrow(_cursor, "quantitySupplied");
          final int _cursorIndexOfUnit = CursorUtil.getColumnIndexOrThrow(_cursor, "unit");
          final int _cursorIndexOfPricePerUnit = CursorUtil.getColumnIndexOrThrow(_cursor, "pricePerUnit");
          final int _cursorIndexOfTotalPaid = CursorUtil.getColumnIndexOrThrow(_cursor, "totalPaid");
          final int _cursorIndexOfPaymentStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "paymentStatus");
          final int _cursorIndexOfBatchNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "batchNumber");
          final int _cursorIndexOfHarvestDate = CursorUtil.getColumnIndexOrThrow(_cursor, "harvestDate");
          final int _cursorIndexOfCooperativeId = CursorUtil.getColumnIndexOrThrow(_cursor, "cooperativeId");
          final int _cursorIndexOfIsSynced = CursorUtil.getColumnIndexOrThrow(_cursor, "isSynced");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final List<SupplyLogEntity> _result = new ArrayList<SupplyLogEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final SupplyLogEntity _item;
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final String _tmpProductId;
            _tmpProductId = _cursor.getString(_cursorIndexOfProductId);
            final String _tmpProductName;
            _tmpProductName = _cursor.getString(_cursorIndexOfProductName);
            final String _tmpFamilyId;
            _tmpFamilyId = _cursor.getString(_cursorIndexOfFamilyId);
            final String _tmpFamilyName;
            _tmpFamilyName = _cursor.getString(_cursorIndexOfFamilyName);
            final String _tmpFamilyVillage;
            _tmpFamilyVillage = _cursor.getString(_cursorIndexOfFamilyVillage);
            final double _tmpQuantitySupplied;
            _tmpQuantitySupplied = _cursor.getDouble(_cursorIndexOfQuantitySupplied);
            final String _tmpUnit;
            _tmpUnit = _cursor.getString(_cursorIndexOfUnit);
            final double _tmpPricePerUnit;
            _tmpPricePerUnit = _cursor.getDouble(_cursorIndexOfPricePerUnit);
            final double _tmpTotalPaid;
            _tmpTotalPaid = _cursor.getDouble(_cursorIndexOfTotalPaid);
            final String _tmpPaymentStatus;
            _tmpPaymentStatus = _cursor.getString(_cursorIndexOfPaymentStatus);
            final String _tmpBatchNumber;
            _tmpBatchNumber = _cursor.getString(_cursorIndexOfBatchNumber);
            final long _tmpHarvestDate;
            _tmpHarvestDate = _cursor.getLong(_cursorIndexOfHarvestDate);
            final String _tmpCooperativeId;
            _tmpCooperativeId = _cursor.getString(_cursorIndexOfCooperativeId);
            final boolean _tmpIsSynced;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsSynced);
            _tmpIsSynced = _tmp != 0;
            final String _tmpNotes;
            _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            _item = new SupplyLogEntity(_tmpId,_tmpProductId,_tmpProductName,_tmpFamilyId,_tmpFamilyName,_tmpFamilyVillage,_tmpQuantitySupplied,_tmpUnit,_tmpPricePerUnit,_tmpTotalPaid,_tmpPaymentStatus,_tmpBatchNumber,_tmpHarvestDate,_tmpCooperativeId,_tmpIsSynced,_tmpNotes);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public Object getTotalEarningsByFamily(final String familyId,
      final Continuation<? super Double> $completion) {
    final String _sql = "SELECT COALESCE(SUM(totalPaid), 0.0) FROM supply_logs WHERE familyId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, familyId);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<Double>() {
      @Override
      @NonNull
      public Double call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Double _result;
          if (_cursor.moveToFirst()) {
            final double _tmp;
            _tmp = _cursor.getDouble(0);
            _result = _tmp;
          } else {
            _result = 0.0;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
