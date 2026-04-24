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
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.budakattusante.data.local.entities.TribalFamilyEntity;
import java.lang.Class;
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
public final class TribalFamilyDao_Impl implements TribalFamilyDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<TribalFamilyEntity> __insertionAdapterOfTribalFamilyEntity;

  private final EntityDeletionOrUpdateAdapter<TribalFamilyEntity> __updateAdapterOfTribalFamilyEntity;

  public TribalFamilyDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfTribalFamilyEntity = new EntityInsertionAdapter<TribalFamilyEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `tribal_families` (`id`,`name`,`headName`,`village`,`phone`,`cooperativeId`,`totalEarnings`,`supplyCount`) VALUES (?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final TribalFamilyEntity entity) {
        statement.bindString(1, entity.getId());
        statement.bindString(2, entity.getName());
        statement.bindString(3, entity.getHeadName());
        statement.bindString(4, entity.getVillage());
        statement.bindString(5, entity.getPhone());
        statement.bindString(6, entity.getCooperativeId());
        statement.bindDouble(7, entity.getTotalEarnings());
        statement.bindLong(8, entity.getSupplyCount());
      }
    };
    this.__updateAdapterOfTribalFamilyEntity = new EntityDeletionOrUpdateAdapter<TribalFamilyEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `tribal_families` SET `id` = ?,`name` = ?,`headName` = ?,`village` = ?,`phone` = ?,`cooperativeId` = ?,`totalEarnings` = ?,`supplyCount` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final TribalFamilyEntity entity) {
        statement.bindString(1, entity.getId());
        statement.bindString(2, entity.getName());
        statement.bindString(3, entity.getHeadName());
        statement.bindString(4, entity.getVillage());
        statement.bindString(5, entity.getPhone());
        statement.bindString(6, entity.getCooperativeId());
        statement.bindDouble(7, entity.getTotalEarnings());
        statement.bindLong(8, entity.getSupplyCount());
        statement.bindString(9, entity.getId());
      }
    };
  }

  @Override
  public Object insertFamily(final TribalFamilyEntity family,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfTribalFamilyEntity.insert(family);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object insertAll(final List<TribalFamilyEntity> families,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfTribalFamilyEntity.insert(families);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateFamily(final TribalFamilyEntity family,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfTribalFamilyEntity.handle(family);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<TribalFamilyEntity>> getFamiliesByCooperative(final String coopId) {
    final String _sql = "SELECT * FROM tribal_families WHERE cooperativeId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, coopId);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"tribal_families"}, new Callable<List<TribalFamilyEntity>>() {
      @Override
      @NonNull
      public List<TribalFamilyEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfHeadName = CursorUtil.getColumnIndexOrThrow(_cursor, "headName");
          final int _cursorIndexOfVillage = CursorUtil.getColumnIndexOrThrow(_cursor, "village");
          final int _cursorIndexOfPhone = CursorUtil.getColumnIndexOrThrow(_cursor, "phone");
          final int _cursorIndexOfCooperativeId = CursorUtil.getColumnIndexOrThrow(_cursor, "cooperativeId");
          final int _cursorIndexOfTotalEarnings = CursorUtil.getColumnIndexOrThrow(_cursor, "totalEarnings");
          final int _cursorIndexOfSupplyCount = CursorUtil.getColumnIndexOrThrow(_cursor, "supplyCount");
          final List<TribalFamilyEntity> _result = new ArrayList<TribalFamilyEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final TribalFamilyEntity _item;
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final String _tmpName;
            _tmpName = _cursor.getString(_cursorIndexOfName);
            final String _tmpHeadName;
            _tmpHeadName = _cursor.getString(_cursorIndexOfHeadName);
            final String _tmpVillage;
            _tmpVillage = _cursor.getString(_cursorIndexOfVillage);
            final String _tmpPhone;
            _tmpPhone = _cursor.getString(_cursorIndexOfPhone);
            final String _tmpCooperativeId;
            _tmpCooperativeId = _cursor.getString(_cursorIndexOfCooperativeId);
            final double _tmpTotalEarnings;
            _tmpTotalEarnings = _cursor.getDouble(_cursorIndexOfTotalEarnings);
            final int _tmpSupplyCount;
            _tmpSupplyCount = _cursor.getInt(_cursorIndexOfSupplyCount);
            _item = new TribalFamilyEntity(_tmpId,_tmpName,_tmpHeadName,_tmpVillage,_tmpPhone,_tmpCooperativeId,_tmpTotalEarnings,_tmpSupplyCount);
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
  public Object getFamilyById(final String id,
      final Continuation<? super TribalFamilyEntity> $completion) {
    final String _sql = "SELECT * FROM tribal_families WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, id);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<TribalFamilyEntity>() {
      @Override
      @Nullable
      public TribalFamilyEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfHeadName = CursorUtil.getColumnIndexOrThrow(_cursor, "headName");
          final int _cursorIndexOfVillage = CursorUtil.getColumnIndexOrThrow(_cursor, "village");
          final int _cursorIndexOfPhone = CursorUtil.getColumnIndexOrThrow(_cursor, "phone");
          final int _cursorIndexOfCooperativeId = CursorUtil.getColumnIndexOrThrow(_cursor, "cooperativeId");
          final int _cursorIndexOfTotalEarnings = CursorUtil.getColumnIndexOrThrow(_cursor, "totalEarnings");
          final int _cursorIndexOfSupplyCount = CursorUtil.getColumnIndexOrThrow(_cursor, "supplyCount");
          final TribalFamilyEntity _result;
          if (_cursor.moveToFirst()) {
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final String _tmpName;
            _tmpName = _cursor.getString(_cursorIndexOfName);
            final String _tmpHeadName;
            _tmpHeadName = _cursor.getString(_cursorIndexOfHeadName);
            final String _tmpVillage;
            _tmpVillage = _cursor.getString(_cursorIndexOfVillage);
            final String _tmpPhone;
            _tmpPhone = _cursor.getString(_cursorIndexOfPhone);
            final String _tmpCooperativeId;
            _tmpCooperativeId = _cursor.getString(_cursorIndexOfCooperativeId);
            final double _tmpTotalEarnings;
            _tmpTotalEarnings = _cursor.getDouble(_cursorIndexOfTotalEarnings);
            final int _tmpSupplyCount;
            _tmpSupplyCount = _cursor.getInt(_cursorIndexOfSupplyCount);
            _result = new TribalFamilyEntity(_tmpId,_tmpName,_tmpHeadName,_tmpVillage,_tmpPhone,_tmpCooperativeId,_tmpTotalEarnings,_tmpSupplyCount);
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

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
