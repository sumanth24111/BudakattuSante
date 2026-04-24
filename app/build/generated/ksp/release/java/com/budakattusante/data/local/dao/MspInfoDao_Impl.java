package com.budakattusante.data.local.dao;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.budakattusante.data.local.entities.MspInfoEntity;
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
public final class MspInfoDao_Impl implements MspInfoDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<MspInfoEntity> __insertionAdapterOfMspInfoEntity;

  public MspInfoDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfMspInfoEntity = new EntityInsertionAdapter<MspInfoEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `msp_info` (`id`,`productName`,`category`,`mspPrice`,`unit`,`effectiveYear`,`state`,`issuedBy`) VALUES (?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final MspInfoEntity entity) {
        statement.bindString(1, entity.getId());
        statement.bindString(2, entity.getProductName());
        statement.bindString(3, entity.getCategory());
        statement.bindDouble(4, entity.getMspPrice());
        statement.bindString(5, entity.getUnit());
        statement.bindString(6, entity.getEffectiveYear());
        statement.bindString(7, entity.getState());
        statement.bindString(8, entity.getIssuedBy());
      }
    };
  }

  @Override
  public Object insertAll(final List<MspInfoEntity> mspList,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfMspInfoEntity.insert(mspList);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object insert(final MspInfoEntity msp, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfMspInfoEntity.insert(msp);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<MspInfoEntity>> getAllMspInfo() {
    final String _sql = "SELECT * FROM msp_info ORDER BY productName ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"msp_info"}, new Callable<List<MspInfoEntity>>() {
      @Override
      @NonNull
      public List<MspInfoEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfProductName = CursorUtil.getColumnIndexOrThrow(_cursor, "productName");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfMspPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "mspPrice");
          final int _cursorIndexOfUnit = CursorUtil.getColumnIndexOrThrow(_cursor, "unit");
          final int _cursorIndexOfEffectiveYear = CursorUtil.getColumnIndexOrThrow(_cursor, "effectiveYear");
          final int _cursorIndexOfState = CursorUtil.getColumnIndexOrThrow(_cursor, "state");
          final int _cursorIndexOfIssuedBy = CursorUtil.getColumnIndexOrThrow(_cursor, "issuedBy");
          final List<MspInfoEntity> _result = new ArrayList<MspInfoEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final MspInfoEntity _item;
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final String _tmpProductName;
            _tmpProductName = _cursor.getString(_cursorIndexOfProductName);
            final String _tmpCategory;
            _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
            final double _tmpMspPrice;
            _tmpMspPrice = _cursor.getDouble(_cursorIndexOfMspPrice);
            final String _tmpUnit;
            _tmpUnit = _cursor.getString(_cursorIndexOfUnit);
            final String _tmpEffectiveYear;
            _tmpEffectiveYear = _cursor.getString(_cursorIndexOfEffectiveYear);
            final String _tmpState;
            _tmpState = _cursor.getString(_cursorIndexOfState);
            final String _tmpIssuedBy;
            _tmpIssuedBy = _cursor.getString(_cursorIndexOfIssuedBy);
            _item = new MspInfoEntity(_tmpId,_tmpProductName,_tmpCategory,_tmpMspPrice,_tmpUnit,_tmpEffectiveYear,_tmpState,_tmpIssuedBy);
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
  public Flow<List<MspInfoEntity>> getMspByCategory(final String category) {
    final String _sql = "SELECT * FROM msp_info WHERE category = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, category);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"msp_info"}, new Callable<List<MspInfoEntity>>() {
      @Override
      @NonNull
      public List<MspInfoEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfProductName = CursorUtil.getColumnIndexOrThrow(_cursor, "productName");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfMspPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "mspPrice");
          final int _cursorIndexOfUnit = CursorUtil.getColumnIndexOrThrow(_cursor, "unit");
          final int _cursorIndexOfEffectiveYear = CursorUtil.getColumnIndexOrThrow(_cursor, "effectiveYear");
          final int _cursorIndexOfState = CursorUtil.getColumnIndexOrThrow(_cursor, "state");
          final int _cursorIndexOfIssuedBy = CursorUtil.getColumnIndexOrThrow(_cursor, "issuedBy");
          final List<MspInfoEntity> _result = new ArrayList<MspInfoEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final MspInfoEntity _item;
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final String _tmpProductName;
            _tmpProductName = _cursor.getString(_cursorIndexOfProductName);
            final String _tmpCategory;
            _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
            final double _tmpMspPrice;
            _tmpMspPrice = _cursor.getDouble(_cursorIndexOfMspPrice);
            final String _tmpUnit;
            _tmpUnit = _cursor.getString(_cursorIndexOfUnit);
            final String _tmpEffectiveYear;
            _tmpEffectiveYear = _cursor.getString(_cursorIndexOfEffectiveYear);
            final String _tmpState;
            _tmpState = _cursor.getString(_cursorIndexOfState);
            final String _tmpIssuedBy;
            _tmpIssuedBy = _cursor.getString(_cursorIndexOfIssuedBy);
            _item = new MspInfoEntity(_tmpId,_tmpProductName,_tmpCategory,_tmpMspPrice,_tmpUnit,_tmpEffectiveYear,_tmpState,_tmpIssuedBy);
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
  public Flow<List<MspInfoEntity>> searchMsp(final String query) {
    final String _sql = "SELECT * FROM msp_info WHERE productName LIKE '%' || ? || '%'";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, query);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"msp_info"}, new Callable<List<MspInfoEntity>>() {
      @Override
      @NonNull
      public List<MspInfoEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfProductName = CursorUtil.getColumnIndexOrThrow(_cursor, "productName");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfMspPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "mspPrice");
          final int _cursorIndexOfUnit = CursorUtil.getColumnIndexOrThrow(_cursor, "unit");
          final int _cursorIndexOfEffectiveYear = CursorUtil.getColumnIndexOrThrow(_cursor, "effectiveYear");
          final int _cursorIndexOfState = CursorUtil.getColumnIndexOrThrow(_cursor, "state");
          final int _cursorIndexOfIssuedBy = CursorUtil.getColumnIndexOrThrow(_cursor, "issuedBy");
          final List<MspInfoEntity> _result = new ArrayList<MspInfoEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final MspInfoEntity _item;
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final String _tmpProductName;
            _tmpProductName = _cursor.getString(_cursorIndexOfProductName);
            final String _tmpCategory;
            _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
            final double _tmpMspPrice;
            _tmpMspPrice = _cursor.getDouble(_cursorIndexOfMspPrice);
            final String _tmpUnit;
            _tmpUnit = _cursor.getString(_cursorIndexOfUnit);
            final String _tmpEffectiveYear;
            _tmpEffectiveYear = _cursor.getString(_cursorIndexOfEffectiveYear);
            final String _tmpState;
            _tmpState = _cursor.getString(_cursorIndexOfState);
            final String _tmpIssuedBy;
            _tmpIssuedBy = _cursor.getString(_cursorIndexOfIssuedBy);
            _item = new MspInfoEntity(_tmpId,_tmpProductName,_tmpCategory,_tmpMspPrice,_tmpUnit,_tmpEffectiveYear,_tmpState,_tmpIssuedBy);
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
