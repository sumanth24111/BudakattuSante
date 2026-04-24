package com.budakattusante.data.local.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.budakattusante.data.local.entities.PreOrderEntity;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Integer;
import java.lang.Long;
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
public final class PreOrderDao_Impl implements PreOrderDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<PreOrderEntity> __insertionAdapterOfPreOrderEntity;

  private final EntityDeletionOrUpdateAdapter<PreOrderEntity> __updateAdapterOfPreOrderEntity;

  private final SharedSQLiteStatement __preparedStmtOfRejectOrder;

  private final SharedSQLiteStatement __preparedStmtOfUpdateOrderStatus;

  private final SharedSQLiteStatement __preparedStmtOfMarkSynced;

  public PreOrderDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfPreOrderEntity = new EntityInsertionAdapter<PreOrderEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `pre_orders` (`id`,`productId`,`productName`,`buyerId`,`buyerName`,`buyerPhone`,`buyerAddress`,`quantityOrdered`,`pricePerUnit`,`totalAmount`,`status`,`isSynced`,`createdAt`,`expectedDelivery`,`cooperativeId`,`rejectionReason`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final PreOrderEntity entity) {
        statement.bindString(1, entity.getId());
        statement.bindString(2, entity.getProductId());
        statement.bindString(3, entity.getProductName());
        statement.bindString(4, entity.getBuyerId());
        statement.bindString(5, entity.getBuyerName());
        statement.bindString(6, entity.getBuyerPhone());
        statement.bindString(7, entity.getBuyerAddress());
        statement.bindLong(8, entity.getQuantityOrdered());
        statement.bindDouble(9, entity.getPricePerUnit());
        statement.bindDouble(10, entity.getTotalAmount());
        statement.bindString(11, entity.getStatus());
        final int _tmp = entity.isSynced() ? 1 : 0;
        statement.bindLong(12, _tmp);
        statement.bindLong(13, entity.getCreatedAt());
        if (entity.getExpectedDelivery() == null) {
          statement.bindNull(14);
        } else {
          statement.bindLong(14, entity.getExpectedDelivery());
        }
        statement.bindString(15, entity.getCooperativeId());
        statement.bindString(16, entity.getRejectionReason());
      }
    };
    this.__updateAdapterOfPreOrderEntity = new EntityDeletionOrUpdateAdapter<PreOrderEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `pre_orders` SET `id` = ?,`productId` = ?,`productName` = ?,`buyerId` = ?,`buyerName` = ?,`buyerPhone` = ?,`buyerAddress` = ?,`quantityOrdered` = ?,`pricePerUnit` = ?,`totalAmount` = ?,`status` = ?,`isSynced` = ?,`createdAt` = ?,`expectedDelivery` = ?,`cooperativeId` = ?,`rejectionReason` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final PreOrderEntity entity) {
        statement.bindString(1, entity.getId());
        statement.bindString(2, entity.getProductId());
        statement.bindString(3, entity.getProductName());
        statement.bindString(4, entity.getBuyerId());
        statement.bindString(5, entity.getBuyerName());
        statement.bindString(6, entity.getBuyerPhone());
        statement.bindString(7, entity.getBuyerAddress());
        statement.bindLong(8, entity.getQuantityOrdered());
        statement.bindDouble(9, entity.getPricePerUnit());
        statement.bindDouble(10, entity.getTotalAmount());
        statement.bindString(11, entity.getStatus());
        final int _tmp = entity.isSynced() ? 1 : 0;
        statement.bindLong(12, _tmp);
        statement.bindLong(13, entity.getCreatedAt());
        if (entity.getExpectedDelivery() == null) {
          statement.bindNull(14);
        } else {
          statement.bindLong(14, entity.getExpectedDelivery());
        }
        statement.bindString(15, entity.getCooperativeId());
        statement.bindString(16, entity.getRejectionReason());
        statement.bindString(17, entity.getId());
      }
    };
    this.__preparedStmtOfRejectOrder = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE pre_orders SET status = ?, rejectionReason = ? WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfUpdateOrderStatus = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE pre_orders SET status = ? WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfMarkSynced = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE pre_orders SET isSynced = 1 WHERE id = ?";
        return _query;
      }
    };
  }

  @Override
  public Object insertOrder(final PreOrderEntity order,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfPreOrderEntity.insert(order);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object insertAll(final List<PreOrderEntity> orders,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfPreOrderEntity.insert(orders);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateOrder(final PreOrderEntity order,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfPreOrderEntity.handle(order);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object rejectOrder(final String orderId, final String status, final String reason,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfRejectOrder.acquire();
        int _argIndex = 1;
        _stmt.bindString(_argIndex, status);
        _argIndex = 2;
        _stmt.bindString(_argIndex, reason);
        _argIndex = 3;
        _stmt.bindString(_argIndex, orderId);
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
          __preparedStmtOfRejectOrder.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object updateOrderStatus(final String orderId, final String status,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateOrderStatus.acquire();
        int _argIndex = 1;
        _stmt.bindString(_argIndex, status);
        _argIndex = 2;
        _stmt.bindString(_argIndex, orderId);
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
          __preparedStmtOfUpdateOrderStatus.release(_stmt);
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
  public Flow<List<PreOrderEntity>> getAllOrders() {
    final String _sql = "SELECT * FROM pre_orders ORDER BY createdAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"pre_orders"}, new Callable<List<PreOrderEntity>>() {
      @Override
      @NonNull
      public List<PreOrderEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfProductId = CursorUtil.getColumnIndexOrThrow(_cursor, "productId");
          final int _cursorIndexOfProductName = CursorUtil.getColumnIndexOrThrow(_cursor, "productName");
          final int _cursorIndexOfBuyerId = CursorUtil.getColumnIndexOrThrow(_cursor, "buyerId");
          final int _cursorIndexOfBuyerName = CursorUtil.getColumnIndexOrThrow(_cursor, "buyerName");
          final int _cursorIndexOfBuyerPhone = CursorUtil.getColumnIndexOrThrow(_cursor, "buyerPhone");
          final int _cursorIndexOfBuyerAddress = CursorUtil.getColumnIndexOrThrow(_cursor, "buyerAddress");
          final int _cursorIndexOfQuantityOrdered = CursorUtil.getColumnIndexOrThrow(_cursor, "quantityOrdered");
          final int _cursorIndexOfPricePerUnit = CursorUtil.getColumnIndexOrThrow(_cursor, "pricePerUnit");
          final int _cursorIndexOfTotalAmount = CursorUtil.getColumnIndexOrThrow(_cursor, "totalAmount");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfIsSynced = CursorUtil.getColumnIndexOrThrow(_cursor, "isSynced");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfExpectedDelivery = CursorUtil.getColumnIndexOrThrow(_cursor, "expectedDelivery");
          final int _cursorIndexOfCooperativeId = CursorUtil.getColumnIndexOrThrow(_cursor, "cooperativeId");
          final int _cursorIndexOfRejectionReason = CursorUtil.getColumnIndexOrThrow(_cursor, "rejectionReason");
          final List<PreOrderEntity> _result = new ArrayList<PreOrderEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final PreOrderEntity _item;
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final String _tmpProductId;
            _tmpProductId = _cursor.getString(_cursorIndexOfProductId);
            final String _tmpProductName;
            _tmpProductName = _cursor.getString(_cursorIndexOfProductName);
            final String _tmpBuyerId;
            _tmpBuyerId = _cursor.getString(_cursorIndexOfBuyerId);
            final String _tmpBuyerName;
            _tmpBuyerName = _cursor.getString(_cursorIndexOfBuyerName);
            final String _tmpBuyerPhone;
            _tmpBuyerPhone = _cursor.getString(_cursorIndexOfBuyerPhone);
            final String _tmpBuyerAddress;
            _tmpBuyerAddress = _cursor.getString(_cursorIndexOfBuyerAddress);
            final int _tmpQuantityOrdered;
            _tmpQuantityOrdered = _cursor.getInt(_cursorIndexOfQuantityOrdered);
            final double _tmpPricePerUnit;
            _tmpPricePerUnit = _cursor.getDouble(_cursorIndexOfPricePerUnit);
            final double _tmpTotalAmount;
            _tmpTotalAmount = _cursor.getDouble(_cursorIndexOfTotalAmount);
            final String _tmpStatus;
            _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
            final boolean _tmpIsSynced;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsSynced);
            _tmpIsSynced = _tmp != 0;
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final Long _tmpExpectedDelivery;
            if (_cursor.isNull(_cursorIndexOfExpectedDelivery)) {
              _tmpExpectedDelivery = null;
            } else {
              _tmpExpectedDelivery = _cursor.getLong(_cursorIndexOfExpectedDelivery);
            }
            final String _tmpCooperativeId;
            _tmpCooperativeId = _cursor.getString(_cursorIndexOfCooperativeId);
            final String _tmpRejectionReason;
            _tmpRejectionReason = _cursor.getString(_cursorIndexOfRejectionReason);
            _item = new PreOrderEntity(_tmpId,_tmpProductId,_tmpProductName,_tmpBuyerId,_tmpBuyerName,_tmpBuyerPhone,_tmpBuyerAddress,_tmpQuantityOrdered,_tmpPricePerUnit,_tmpTotalAmount,_tmpStatus,_tmpIsSynced,_tmpCreatedAt,_tmpExpectedDelivery,_tmpCooperativeId,_tmpRejectionReason);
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
  public Object getOrderById(final String orderId,
      final Continuation<? super PreOrderEntity> $completion) {
    final String _sql = "SELECT * FROM pre_orders WHERE id = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, orderId);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<PreOrderEntity>() {
      @Override
      @Nullable
      public PreOrderEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfProductId = CursorUtil.getColumnIndexOrThrow(_cursor, "productId");
          final int _cursorIndexOfProductName = CursorUtil.getColumnIndexOrThrow(_cursor, "productName");
          final int _cursorIndexOfBuyerId = CursorUtil.getColumnIndexOrThrow(_cursor, "buyerId");
          final int _cursorIndexOfBuyerName = CursorUtil.getColumnIndexOrThrow(_cursor, "buyerName");
          final int _cursorIndexOfBuyerPhone = CursorUtil.getColumnIndexOrThrow(_cursor, "buyerPhone");
          final int _cursorIndexOfBuyerAddress = CursorUtil.getColumnIndexOrThrow(_cursor, "buyerAddress");
          final int _cursorIndexOfQuantityOrdered = CursorUtil.getColumnIndexOrThrow(_cursor, "quantityOrdered");
          final int _cursorIndexOfPricePerUnit = CursorUtil.getColumnIndexOrThrow(_cursor, "pricePerUnit");
          final int _cursorIndexOfTotalAmount = CursorUtil.getColumnIndexOrThrow(_cursor, "totalAmount");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfIsSynced = CursorUtil.getColumnIndexOrThrow(_cursor, "isSynced");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfExpectedDelivery = CursorUtil.getColumnIndexOrThrow(_cursor, "expectedDelivery");
          final int _cursorIndexOfCooperativeId = CursorUtil.getColumnIndexOrThrow(_cursor, "cooperativeId");
          final int _cursorIndexOfRejectionReason = CursorUtil.getColumnIndexOrThrow(_cursor, "rejectionReason");
          final PreOrderEntity _result;
          if (_cursor.moveToFirst()) {
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final String _tmpProductId;
            _tmpProductId = _cursor.getString(_cursorIndexOfProductId);
            final String _tmpProductName;
            _tmpProductName = _cursor.getString(_cursorIndexOfProductName);
            final String _tmpBuyerId;
            _tmpBuyerId = _cursor.getString(_cursorIndexOfBuyerId);
            final String _tmpBuyerName;
            _tmpBuyerName = _cursor.getString(_cursorIndexOfBuyerName);
            final String _tmpBuyerPhone;
            _tmpBuyerPhone = _cursor.getString(_cursorIndexOfBuyerPhone);
            final String _tmpBuyerAddress;
            _tmpBuyerAddress = _cursor.getString(_cursorIndexOfBuyerAddress);
            final int _tmpQuantityOrdered;
            _tmpQuantityOrdered = _cursor.getInt(_cursorIndexOfQuantityOrdered);
            final double _tmpPricePerUnit;
            _tmpPricePerUnit = _cursor.getDouble(_cursorIndexOfPricePerUnit);
            final double _tmpTotalAmount;
            _tmpTotalAmount = _cursor.getDouble(_cursorIndexOfTotalAmount);
            final String _tmpStatus;
            _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
            final boolean _tmpIsSynced;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsSynced);
            _tmpIsSynced = _tmp != 0;
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final Long _tmpExpectedDelivery;
            if (_cursor.isNull(_cursorIndexOfExpectedDelivery)) {
              _tmpExpectedDelivery = null;
            } else {
              _tmpExpectedDelivery = _cursor.getLong(_cursorIndexOfExpectedDelivery);
            }
            final String _tmpCooperativeId;
            _tmpCooperativeId = _cursor.getString(_cursorIndexOfCooperativeId);
            final String _tmpRejectionReason;
            _tmpRejectionReason = _cursor.getString(_cursorIndexOfRejectionReason);
            _result = new PreOrderEntity(_tmpId,_tmpProductId,_tmpProductName,_tmpBuyerId,_tmpBuyerName,_tmpBuyerPhone,_tmpBuyerAddress,_tmpQuantityOrdered,_tmpPricePerUnit,_tmpTotalAmount,_tmpStatus,_tmpIsSynced,_tmpCreatedAt,_tmpExpectedDelivery,_tmpCooperativeId,_tmpRejectionReason);
          } else {
            _result = null;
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
  public Flow<List<PreOrderEntity>> getOrdersByBuyer(final String buyerId) {
    final String _sql = "SELECT * FROM pre_orders WHERE buyerId = ? ORDER BY createdAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, buyerId);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"pre_orders"}, new Callable<List<PreOrderEntity>>() {
      @Override
      @NonNull
      public List<PreOrderEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfProductId = CursorUtil.getColumnIndexOrThrow(_cursor, "productId");
          final int _cursorIndexOfProductName = CursorUtil.getColumnIndexOrThrow(_cursor, "productName");
          final int _cursorIndexOfBuyerId = CursorUtil.getColumnIndexOrThrow(_cursor, "buyerId");
          final int _cursorIndexOfBuyerName = CursorUtil.getColumnIndexOrThrow(_cursor, "buyerName");
          final int _cursorIndexOfBuyerPhone = CursorUtil.getColumnIndexOrThrow(_cursor, "buyerPhone");
          final int _cursorIndexOfBuyerAddress = CursorUtil.getColumnIndexOrThrow(_cursor, "buyerAddress");
          final int _cursorIndexOfQuantityOrdered = CursorUtil.getColumnIndexOrThrow(_cursor, "quantityOrdered");
          final int _cursorIndexOfPricePerUnit = CursorUtil.getColumnIndexOrThrow(_cursor, "pricePerUnit");
          final int _cursorIndexOfTotalAmount = CursorUtil.getColumnIndexOrThrow(_cursor, "totalAmount");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfIsSynced = CursorUtil.getColumnIndexOrThrow(_cursor, "isSynced");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfExpectedDelivery = CursorUtil.getColumnIndexOrThrow(_cursor, "expectedDelivery");
          final int _cursorIndexOfCooperativeId = CursorUtil.getColumnIndexOrThrow(_cursor, "cooperativeId");
          final int _cursorIndexOfRejectionReason = CursorUtil.getColumnIndexOrThrow(_cursor, "rejectionReason");
          final List<PreOrderEntity> _result = new ArrayList<PreOrderEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final PreOrderEntity _item;
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final String _tmpProductId;
            _tmpProductId = _cursor.getString(_cursorIndexOfProductId);
            final String _tmpProductName;
            _tmpProductName = _cursor.getString(_cursorIndexOfProductName);
            final String _tmpBuyerId;
            _tmpBuyerId = _cursor.getString(_cursorIndexOfBuyerId);
            final String _tmpBuyerName;
            _tmpBuyerName = _cursor.getString(_cursorIndexOfBuyerName);
            final String _tmpBuyerPhone;
            _tmpBuyerPhone = _cursor.getString(_cursorIndexOfBuyerPhone);
            final String _tmpBuyerAddress;
            _tmpBuyerAddress = _cursor.getString(_cursorIndexOfBuyerAddress);
            final int _tmpQuantityOrdered;
            _tmpQuantityOrdered = _cursor.getInt(_cursorIndexOfQuantityOrdered);
            final double _tmpPricePerUnit;
            _tmpPricePerUnit = _cursor.getDouble(_cursorIndexOfPricePerUnit);
            final double _tmpTotalAmount;
            _tmpTotalAmount = _cursor.getDouble(_cursorIndexOfTotalAmount);
            final String _tmpStatus;
            _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
            final boolean _tmpIsSynced;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsSynced);
            _tmpIsSynced = _tmp != 0;
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final Long _tmpExpectedDelivery;
            if (_cursor.isNull(_cursorIndexOfExpectedDelivery)) {
              _tmpExpectedDelivery = null;
            } else {
              _tmpExpectedDelivery = _cursor.getLong(_cursorIndexOfExpectedDelivery);
            }
            final String _tmpCooperativeId;
            _tmpCooperativeId = _cursor.getString(_cursorIndexOfCooperativeId);
            final String _tmpRejectionReason;
            _tmpRejectionReason = _cursor.getString(_cursorIndexOfRejectionReason);
            _item = new PreOrderEntity(_tmpId,_tmpProductId,_tmpProductName,_tmpBuyerId,_tmpBuyerName,_tmpBuyerPhone,_tmpBuyerAddress,_tmpQuantityOrdered,_tmpPricePerUnit,_tmpTotalAmount,_tmpStatus,_tmpIsSynced,_tmpCreatedAt,_tmpExpectedDelivery,_tmpCooperativeId,_tmpRejectionReason);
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
  public Flow<List<PreOrderEntity>> getOrdersByProduct(final String productId) {
    final String _sql = "SELECT * FROM pre_orders WHERE productId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, productId);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"pre_orders"}, new Callable<List<PreOrderEntity>>() {
      @Override
      @NonNull
      public List<PreOrderEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfProductId = CursorUtil.getColumnIndexOrThrow(_cursor, "productId");
          final int _cursorIndexOfProductName = CursorUtil.getColumnIndexOrThrow(_cursor, "productName");
          final int _cursorIndexOfBuyerId = CursorUtil.getColumnIndexOrThrow(_cursor, "buyerId");
          final int _cursorIndexOfBuyerName = CursorUtil.getColumnIndexOrThrow(_cursor, "buyerName");
          final int _cursorIndexOfBuyerPhone = CursorUtil.getColumnIndexOrThrow(_cursor, "buyerPhone");
          final int _cursorIndexOfBuyerAddress = CursorUtil.getColumnIndexOrThrow(_cursor, "buyerAddress");
          final int _cursorIndexOfQuantityOrdered = CursorUtil.getColumnIndexOrThrow(_cursor, "quantityOrdered");
          final int _cursorIndexOfPricePerUnit = CursorUtil.getColumnIndexOrThrow(_cursor, "pricePerUnit");
          final int _cursorIndexOfTotalAmount = CursorUtil.getColumnIndexOrThrow(_cursor, "totalAmount");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfIsSynced = CursorUtil.getColumnIndexOrThrow(_cursor, "isSynced");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfExpectedDelivery = CursorUtil.getColumnIndexOrThrow(_cursor, "expectedDelivery");
          final int _cursorIndexOfCooperativeId = CursorUtil.getColumnIndexOrThrow(_cursor, "cooperativeId");
          final int _cursorIndexOfRejectionReason = CursorUtil.getColumnIndexOrThrow(_cursor, "rejectionReason");
          final List<PreOrderEntity> _result = new ArrayList<PreOrderEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final PreOrderEntity _item;
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final String _tmpProductId;
            _tmpProductId = _cursor.getString(_cursorIndexOfProductId);
            final String _tmpProductName;
            _tmpProductName = _cursor.getString(_cursorIndexOfProductName);
            final String _tmpBuyerId;
            _tmpBuyerId = _cursor.getString(_cursorIndexOfBuyerId);
            final String _tmpBuyerName;
            _tmpBuyerName = _cursor.getString(_cursorIndexOfBuyerName);
            final String _tmpBuyerPhone;
            _tmpBuyerPhone = _cursor.getString(_cursorIndexOfBuyerPhone);
            final String _tmpBuyerAddress;
            _tmpBuyerAddress = _cursor.getString(_cursorIndexOfBuyerAddress);
            final int _tmpQuantityOrdered;
            _tmpQuantityOrdered = _cursor.getInt(_cursorIndexOfQuantityOrdered);
            final double _tmpPricePerUnit;
            _tmpPricePerUnit = _cursor.getDouble(_cursorIndexOfPricePerUnit);
            final double _tmpTotalAmount;
            _tmpTotalAmount = _cursor.getDouble(_cursorIndexOfTotalAmount);
            final String _tmpStatus;
            _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
            final boolean _tmpIsSynced;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsSynced);
            _tmpIsSynced = _tmp != 0;
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final Long _tmpExpectedDelivery;
            if (_cursor.isNull(_cursorIndexOfExpectedDelivery)) {
              _tmpExpectedDelivery = null;
            } else {
              _tmpExpectedDelivery = _cursor.getLong(_cursorIndexOfExpectedDelivery);
            }
            final String _tmpCooperativeId;
            _tmpCooperativeId = _cursor.getString(_cursorIndexOfCooperativeId);
            final String _tmpRejectionReason;
            _tmpRejectionReason = _cursor.getString(_cursorIndexOfRejectionReason);
            _item = new PreOrderEntity(_tmpId,_tmpProductId,_tmpProductName,_tmpBuyerId,_tmpBuyerName,_tmpBuyerPhone,_tmpBuyerAddress,_tmpQuantityOrdered,_tmpPricePerUnit,_tmpTotalAmount,_tmpStatus,_tmpIsSynced,_tmpCreatedAt,_tmpExpectedDelivery,_tmpCooperativeId,_tmpRejectionReason);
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
  public Object getUnsyncedOrders(final Continuation<? super List<PreOrderEntity>> $completion) {
    final String _sql = "SELECT * FROM pre_orders WHERE isSynced = 0";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<PreOrderEntity>>() {
      @Override
      @NonNull
      public List<PreOrderEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfProductId = CursorUtil.getColumnIndexOrThrow(_cursor, "productId");
          final int _cursorIndexOfProductName = CursorUtil.getColumnIndexOrThrow(_cursor, "productName");
          final int _cursorIndexOfBuyerId = CursorUtil.getColumnIndexOrThrow(_cursor, "buyerId");
          final int _cursorIndexOfBuyerName = CursorUtil.getColumnIndexOrThrow(_cursor, "buyerName");
          final int _cursorIndexOfBuyerPhone = CursorUtil.getColumnIndexOrThrow(_cursor, "buyerPhone");
          final int _cursorIndexOfBuyerAddress = CursorUtil.getColumnIndexOrThrow(_cursor, "buyerAddress");
          final int _cursorIndexOfQuantityOrdered = CursorUtil.getColumnIndexOrThrow(_cursor, "quantityOrdered");
          final int _cursorIndexOfPricePerUnit = CursorUtil.getColumnIndexOrThrow(_cursor, "pricePerUnit");
          final int _cursorIndexOfTotalAmount = CursorUtil.getColumnIndexOrThrow(_cursor, "totalAmount");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfIsSynced = CursorUtil.getColumnIndexOrThrow(_cursor, "isSynced");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfExpectedDelivery = CursorUtil.getColumnIndexOrThrow(_cursor, "expectedDelivery");
          final int _cursorIndexOfCooperativeId = CursorUtil.getColumnIndexOrThrow(_cursor, "cooperativeId");
          final int _cursorIndexOfRejectionReason = CursorUtil.getColumnIndexOrThrow(_cursor, "rejectionReason");
          final List<PreOrderEntity> _result = new ArrayList<PreOrderEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final PreOrderEntity _item;
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final String _tmpProductId;
            _tmpProductId = _cursor.getString(_cursorIndexOfProductId);
            final String _tmpProductName;
            _tmpProductName = _cursor.getString(_cursorIndexOfProductName);
            final String _tmpBuyerId;
            _tmpBuyerId = _cursor.getString(_cursorIndexOfBuyerId);
            final String _tmpBuyerName;
            _tmpBuyerName = _cursor.getString(_cursorIndexOfBuyerName);
            final String _tmpBuyerPhone;
            _tmpBuyerPhone = _cursor.getString(_cursorIndexOfBuyerPhone);
            final String _tmpBuyerAddress;
            _tmpBuyerAddress = _cursor.getString(_cursorIndexOfBuyerAddress);
            final int _tmpQuantityOrdered;
            _tmpQuantityOrdered = _cursor.getInt(_cursorIndexOfQuantityOrdered);
            final double _tmpPricePerUnit;
            _tmpPricePerUnit = _cursor.getDouble(_cursorIndexOfPricePerUnit);
            final double _tmpTotalAmount;
            _tmpTotalAmount = _cursor.getDouble(_cursorIndexOfTotalAmount);
            final String _tmpStatus;
            _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
            final boolean _tmpIsSynced;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsSynced);
            _tmpIsSynced = _tmp != 0;
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final Long _tmpExpectedDelivery;
            if (_cursor.isNull(_cursorIndexOfExpectedDelivery)) {
              _tmpExpectedDelivery = null;
            } else {
              _tmpExpectedDelivery = _cursor.getLong(_cursorIndexOfExpectedDelivery);
            }
            final String _tmpCooperativeId;
            _tmpCooperativeId = _cursor.getString(_cursorIndexOfCooperativeId);
            final String _tmpRejectionReason;
            _tmpRejectionReason = _cursor.getString(_cursorIndexOfRejectionReason);
            _item = new PreOrderEntity(_tmpId,_tmpProductId,_tmpProductName,_tmpBuyerId,_tmpBuyerName,_tmpBuyerPhone,_tmpBuyerAddress,_tmpQuantityOrdered,_tmpPricePerUnit,_tmpTotalAmount,_tmpStatus,_tmpIsSynced,_tmpCreatedAt,_tmpExpectedDelivery,_tmpCooperativeId,_tmpRejectionReason);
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
  public Object getTotalOrderedQuantity(final String productId,
      final Continuation<? super Integer> $completion) {
    final String _sql = "SELECT COALESCE(SUM(quantityOrdered), 0) FROM pre_orders WHERE productId = ? AND status != 'CANCELLED'";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, productId);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Integer _result;
          if (_cursor.moveToFirst()) {
            final int _tmp;
            _tmp = _cursor.getInt(0);
            _result = _tmp;
          } else {
            _result = 0;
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
  public Flow<List<PreOrderEntity>> getOrdersByCooperative(final String coopId) {
    final String _sql = "SELECT * FROM pre_orders WHERE cooperativeId = ? ORDER BY createdAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, coopId);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"pre_orders"}, new Callable<List<PreOrderEntity>>() {
      @Override
      @NonNull
      public List<PreOrderEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfProductId = CursorUtil.getColumnIndexOrThrow(_cursor, "productId");
          final int _cursorIndexOfProductName = CursorUtil.getColumnIndexOrThrow(_cursor, "productName");
          final int _cursorIndexOfBuyerId = CursorUtil.getColumnIndexOrThrow(_cursor, "buyerId");
          final int _cursorIndexOfBuyerName = CursorUtil.getColumnIndexOrThrow(_cursor, "buyerName");
          final int _cursorIndexOfBuyerPhone = CursorUtil.getColumnIndexOrThrow(_cursor, "buyerPhone");
          final int _cursorIndexOfBuyerAddress = CursorUtil.getColumnIndexOrThrow(_cursor, "buyerAddress");
          final int _cursorIndexOfQuantityOrdered = CursorUtil.getColumnIndexOrThrow(_cursor, "quantityOrdered");
          final int _cursorIndexOfPricePerUnit = CursorUtil.getColumnIndexOrThrow(_cursor, "pricePerUnit");
          final int _cursorIndexOfTotalAmount = CursorUtil.getColumnIndexOrThrow(_cursor, "totalAmount");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfIsSynced = CursorUtil.getColumnIndexOrThrow(_cursor, "isSynced");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfExpectedDelivery = CursorUtil.getColumnIndexOrThrow(_cursor, "expectedDelivery");
          final int _cursorIndexOfCooperativeId = CursorUtil.getColumnIndexOrThrow(_cursor, "cooperativeId");
          final int _cursorIndexOfRejectionReason = CursorUtil.getColumnIndexOrThrow(_cursor, "rejectionReason");
          final List<PreOrderEntity> _result = new ArrayList<PreOrderEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final PreOrderEntity _item;
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final String _tmpProductId;
            _tmpProductId = _cursor.getString(_cursorIndexOfProductId);
            final String _tmpProductName;
            _tmpProductName = _cursor.getString(_cursorIndexOfProductName);
            final String _tmpBuyerId;
            _tmpBuyerId = _cursor.getString(_cursorIndexOfBuyerId);
            final String _tmpBuyerName;
            _tmpBuyerName = _cursor.getString(_cursorIndexOfBuyerName);
            final String _tmpBuyerPhone;
            _tmpBuyerPhone = _cursor.getString(_cursorIndexOfBuyerPhone);
            final String _tmpBuyerAddress;
            _tmpBuyerAddress = _cursor.getString(_cursorIndexOfBuyerAddress);
            final int _tmpQuantityOrdered;
            _tmpQuantityOrdered = _cursor.getInt(_cursorIndexOfQuantityOrdered);
            final double _tmpPricePerUnit;
            _tmpPricePerUnit = _cursor.getDouble(_cursorIndexOfPricePerUnit);
            final double _tmpTotalAmount;
            _tmpTotalAmount = _cursor.getDouble(_cursorIndexOfTotalAmount);
            final String _tmpStatus;
            _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
            final boolean _tmpIsSynced;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsSynced);
            _tmpIsSynced = _tmp != 0;
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final Long _tmpExpectedDelivery;
            if (_cursor.isNull(_cursorIndexOfExpectedDelivery)) {
              _tmpExpectedDelivery = null;
            } else {
              _tmpExpectedDelivery = _cursor.getLong(_cursorIndexOfExpectedDelivery);
            }
            final String _tmpCooperativeId;
            _tmpCooperativeId = _cursor.getString(_cursorIndexOfCooperativeId);
            final String _tmpRejectionReason;
            _tmpRejectionReason = _cursor.getString(_cursorIndexOfRejectionReason);
            _item = new PreOrderEntity(_tmpId,_tmpProductId,_tmpProductName,_tmpBuyerId,_tmpBuyerName,_tmpBuyerPhone,_tmpBuyerAddress,_tmpQuantityOrdered,_tmpPricePerUnit,_tmpTotalAmount,_tmpStatus,_tmpIsSynced,_tmpCreatedAt,_tmpExpectedDelivery,_tmpCooperativeId,_tmpRejectionReason);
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

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
