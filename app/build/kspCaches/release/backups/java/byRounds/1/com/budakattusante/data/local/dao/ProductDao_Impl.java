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
import com.budakattusante.data.local.entities.ProductEntity;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Integer;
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
public final class ProductDao_Impl implements ProductDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<ProductEntity> __insertionAdapterOfProductEntity;

  private final EntityDeletionOrUpdateAdapter<ProductEntity> __deletionAdapterOfProductEntity;

  private final EntityDeletionOrUpdateAdapter<ProductEntity> __updateAdapterOfProductEntity;

  private final SharedSQLiteStatement __preparedStmtOfDecrementStock;

  private final SharedSQLiteStatement __preparedStmtOfMarkSynced;

  public ProductDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfProductEntity = new EntityInsertionAdapter<ProductEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `forest_products` (`id`,`name`,`nameKannada`,`description`,`descriptionAudioUrl`,`category`,`imageUrls`,`pricePerUnit`,`unit`,`mspPrice`,`availableStock`,`maxPreOrderStock`,`season`,`harvestMonth`,`cooperativeId`,`isAvailable`,`isSynced`,`createdAt`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final ProductEntity entity) {
        statement.bindString(1, entity.getId());
        statement.bindString(2, entity.getName());
        statement.bindString(3, entity.getNameKannada());
        statement.bindString(4, entity.getDescription());
        statement.bindString(5, entity.getDescriptionAudioUrl());
        statement.bindString(6, entity.getCategory());
        statement.bindString(7, entity.getImageUrls());
        statement.bindDouble(8, entity.getPricePerUnit());
        statement.bindString(9, entity.getUnit());
        statement.bindDouble(10, entity.getMspPrice());
        statement.bindLong(11, entity.getAvailableStock());
        statement.bindLong(12, entity.getMaxPreOrderStock());
        statement.bindString(13, entity.getSeason());
        statement.bindString(14, entity.getHarvestMonth());
        statement.bindString(15, entity.getCooperativeId());
        final int _tmp = entity.isAvailable() ? 1 : 0;
        statement.bindLong(16, _tmp);
        final int _tmp_1 = entity.isSynced() ? 1 : 0;
        statement.bindLong(17, _tmp_1);
        statement.bindLong(18, entity.getCreatedAt());
      }
    };
    this.__deletionAdapterOfProductEntity = new EntityDeletionOrUpdateAdapter<ProductEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `forest_products` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final ProductEntity entity) {
        statement.bindString(1, entity.getId());
      }
    };
    this.__updateAdapterOfProductEntity = new EntityDeletionOrUpdateAdapter<ProductEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `forest_products` SET `id` = ?,`name` = ?,`nameKannada` = ?,`description` = ?,`descriptionAudioUrl` = ?,`category` = ?,`imageUrls` = ?,`pricePerUnit` = ?,`unit` = ?,`mspPrice` = ?,`availableStock` = ?,`maxPreOrderStock` = ?,`season` = ?,`harvestMonth` = ?,`cooperativeId` = ?,`isAvailable` = ?,`isSynced` = ?,`createdAt` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final ProductEntity entity) {
        statement.bindString(1, entity.getId());
        statement.bindString(2, entity.getName());
        statement.bindString(3, entity.getNameKannada());
        statement.bindString(4, entity.getDescription());
        statement.bindString(5, entity.getDescriptionAudioUrl());
        statement.bindString(6, entity.getCategory());
        statement.bindString(7, entity.getImageUrls());
        statement.bindDouble(8, entity.getPricePerUnit());
        statement.bindString(9, entity.getUnit());
        statement.bindDouble(10, entity.getMspPrice());
        statement.bindLong(11, entity.getAvailableStock());
        statement.bindLong(12, entity.getMaxPreOrderStock());
        statement.bindString(13, entity.getSeason());
        statement.bindString(14, entity.getHarvestMonth());
        statement.bindString(15, entity.getCooperativeId());
        final int _tmp = entity.isAvailable() ? 1 : 0;
        statement.bindLong(16, _tmp);
        final int _tmp_1 = entity.isSynced() ? 1 : 0;
        statement.bindLong(17, _tmp_1);
        statement.bindLong(18, entity.getCreatedAt());
        statement.bindString(19, entity.getId());
      }
    };
    this.__preparedStmtOfDecrementStock = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE forest_products SET availableStock = availableStock - ? WHERE id = ? AND availableStock >= ?";
        return _query;
      }
    };
    this.__preparedStmtOfMarkSynced = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE forest_products SET isSynced = 1 WHERE id = ?";
        return _query;
      }
    };
  }

  @Override
  public Object insertProduct(final ProductEntity product,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfProductEntity.insert(product);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object insertAll(final List<ProductEntity> products,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfProductEntity.insert(products);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteProduct(final ProductEntity product,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfProductEntity.handle(product);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateProduct(final ProductEntity product,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfProductEntity.handle(product);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object decrementStock(final String productId, final int qty,
      final Continuation<? super Integer> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDecrementStock.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, qty);
        _argIndex = 2;
        _stmt.bindString(_argIndex, productId);
        _argIndex = 3;
        _stmt.bindLong(_argIndex, qty);
        try {
          __db.beginTransaction();
          try {
            final Integer _result = _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return _result;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfDecrementStock.release(_stmt);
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
  public Flow<List<ProductEntity>> getAllProducts() {
    final String _sql = "SELECT * FROM forest_products WHERE isAvailable = 1 ORDER BY createdAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"forest_products"}, new Callable<List<ProductEntity>>() {
      @Override
      @NonNull
      public List<ProductEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfNameKannada = CursorUtil.getColumnIndexOrThrow(_cursor, "nameKannada");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfDescriptionAudioUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "descriptionAudioUrl");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfImageUrls = CursorUtil.getColumnIndexOrThrow(_cursor, "imageUrls");
          final int _cursorIndexOfPricePerUnit = CursorUtil.getColumnIndexOrThrow(_cursor, "pricePerUnit");
          final int _cursorIndexOfUnit = CursorUtil.getColumnIndexOrThrow(_cursor, "unit");
          final int _cursorIndexOfMspPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "mspPrice");
          final int _cursorIndexOfAvailableStock = CursorUtil.getColumnIndexOrThrow(_cursor, "availableStock");
          final int _cursorIndexOfMaxPreOrderStock = CursorUtil.getColumnIndexOrThrow(_cursor, "maxPreOrderStock");
          final int _cursorIndexOfSeason = CursorUtil.getColumnIndexOrThrow(_cursor, "season");
          final int _cursorIndexOfHarvestMonth = CursorUtil.getColumnIndexOrThrow(_cursor, "harvestMonth");
          final int _cursorIndexOfCooperativeId = CursorUtil.getColumnIndexOrThrow(_cursor, "cooperativeId");
          final int _cursorIndexOfIsAvailable = CursorUtil.getColumnIndexOrThrow(_cursor, "isAvailable");
          final int _cursorIndexOfIsSynced = CursorUtil.getColumnIndexOrThrow(_cursor, "isSynced");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final List<ProductEntity> _result = new ArrayList<ProductEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ProductEntity _item;
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final String _tmpName;
            _tmpName = _cursor.getString(_cursorIndexOfName);
            final String _tmpNameKannada;
            _tmpNameKannada = _cursor.getString(_cursorIndexOfNameKannada);
            final String _tmpDescription;
            _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            final String _tmpDescriptionAudioUrl;
            _tmpDescriptionAudioUrl = _cursor.getString(_cursorIndexOfDescriptionAudioUrl);
            final String _tmpCategory;
            _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
            final String _tmpImageUrls;
            _tmpImageUrls = _cursor.getString(_cursorIndexOfImageUrls);
            final double _tmpPricePerUnit;
            _tmpPricePerUnit = _cursor.getDouble(_cursorIndexOfPricePerUnit);
            final String _tmpUnit;
            _tmpUnit = _cursor.getString(_cursorIndexOfUnit);
            final double _tmpMspPrice;
            _tmpMspPrice = _cursor.getDouble(_cursorIndexOfMspPrice);
            final int _tmpAvailableStock;
            _tmpAvailableStock = _cursor.getInt(_cursorIndexOfAvailableStock);
            final int _tmpMaxPreOrderStock;
            _tmpMaxPreOrderStock = _cursor.getInt(_cursorIndexOfMaxPreOrderStock);
            final String _tmpSeason;
            _tmpSeason = _cursor.getString(_cursorIndexOfSeason);
            final String _tmpHarvestMonth;
            _tmpHarvestMonth = _cursor.getString(_cursorIndexOfHarvestMonth);
            final String _tmpCooperativeId;
            _tmpCooperativeId = _cursor.getString(_cursorIndexOfCooperativeId);
            final boolean _tmpIsAvailable;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsAvailable);
            _tmpIsAvailable = _tmp != 0;
            final boolean _tmpIsSynced;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsSynced);
            _tmpIsSynced = _tmp_1 != 0;
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _item = new ProductEntity(_tmpId,_tmpName,_tmpNameKannada,_tmpDescription,_tmpDescriptionAudioUrl,_tmpCategory,_tmpImageUrls,_tmpPricePerUnit,_tmpUnit,_tmpMspPrice,_tmpAvailableStock,_tmpMaxPreOrderStock,_tmpSeason,_tmpHarvestMonth,_tmpCooperativeId,_tmpIsAvailable,_tmpIsSynced,_tmpCreatedAt);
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
  public Flow<List<ProductEntity>> getProductsByCategory(final String category) {
    final String _sql = "SELECT * FROM forest_products WHERE category = ? AND isAvailable = 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, category);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"forest_products"}, new Callable<List<ProductEntity>>() {
      @Override
      @NonNull
      public List<ProductEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfNameKannada = CursorUtil.getColumnIndexOrThrow(_cursor, "nameKannada");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfDescriptionAudioUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "descriptionAudioUrl");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfImageUrls = CursorUtil.getColumnIndexOrThrow(_cursor, "imageUrls");
          final int _cursorIndexOfPricePerUnit = CursorUtil.getColumnIndexOrThrow(_cursor, "pricePerUnit");
          final int _cursorIndexOfUnit = CursorUtil.getColumnIndexOrThrow(_cursor, "unit");
          final int _cursorIndexOfMspPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "mspPrice");
          final int _cursorIndexOfAvailableStock = CursorUtil.getColumnIndexOrThrow(_cursor, "availableStock");
          final int _cursorIndexOfMaxPreOrderStock = CursorUtil.getColumnIndexOrThrow(_cursor, "maxPreOrderStock");
          final int _cursorIndexOfSeason = CursorUtil.getColumnIndexOrThrow(_cursor, "season");
          final int _cursorIndexOfHarvestMonth = CursorUtil.getColumnIndexOrThrow(_cursor, "harvestMonth");
          final int _cursorIndexOfCooperativeId = CursorUtil.getColumnIndexOrThrow(_cursor, "cooperativeId");
          final int _cursorIndexOfIsAvailable = CursorUtil.getColumnIndexOrThrow(_cursor, "isAvailable");
          final int _cursorIndexOfIsSynced = CursorUtil.getColumnIndexOrThrow(_cursor, "isSynced");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final List<ProductEntity> _result = new ArrayList<ProductEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ProductEntity _item;
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final String _tmpName;
            _tmpName = _cursor.getString(_cursorIndexOfName);
            final String _tmpNameKannada;
            _tmpNameKannada = _cursor.getString(_cursorIndexOfNameKannada);
            final String _tmpDescription;
            _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            final String _tmpDescriptionAudioUrl;
            _tmpDescriptionAudioUrl = _cursor.getString(_cursorIndexOfDescriptionAudioUrl);
            final String _tmpCategory;
            _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
            final String _tmpImageUrls;
            _tmpImageUrls = _cursor.getString(_cursorIndexOfImageUrls);
            final double _tmpPricePerUnit;
            _tmpPricePerUnit = _cursor.getDouble(_cursorIndexOfPricePerUnit);
            final String _tmpUnit;
            _tmpUnit = _cursor.getString(_cursorIndexOfUnit);
            final double _tmpMspPrice;
            _tmpMspPrice = _cursor.getDouble(_cursorIndexOfMspPrice);
            final int _tmpAvailableStock;
            _tmpAvailableStock = _cursor.getInt(_cursorIndexOfAvailableStock);
            final int _tmpMaxPreOrderStock;
            _tmpMaxPreOrderStock = _cursor.getInt(_cursorIndexOfMaxPreOrderStock);
            final String _tmpSeason;
            _tmpSeason = _cursor.getString(_cursorIndexOfSeason);
            final String _tmpHarvestMonth;
            _tmpHarvestMonth = _cursor.getString(_cursorIndexOfHarvestMonth);
            final String _tmpCooperativeId;
            _tmpCooperativeId = _cursor.getString(_cursorIndexOfCooperativeId);
            final boolean _tmpIsAvailable;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsAvailable);
            _tmpIsAvailable = _tmp != 0;
            final boolean _tmpIsSynced;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsSynced);
            _tmpIsSynced = _tmp_1 != 0;
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _item = new ProductEntity(_tmpId,_tmpName,_tmpNameKannada,_tmpDescription,_tmpDescriptionAudioUrl,_tmpCategory,_tmpImageUrls,_tmpPricePerUnit,_tmpUnit,_tmpMspPrice,_tmpAvailableStock,_tmpMaxPreOrderStock,_tmpSeason,_tmpHarvestMonth,_tmpCooperativeId,_tmpIsAvailable,_tmpIsSynced,_tmpCreatedAt);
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
  public Object getProductById(final String id,
      final Continuation<? super ProductEntity> $completion) {
    final String _sql = "SELECT * FROM forest_products WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, id);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<ProductEntity>() {
      @Override
      @Nullable
      public ProductEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfNameKannada = CursorUtil.getColumnIndexOrThrow(_cursor, "nameKannada");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfDescriptionAudioUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "descriptionAudioUrl");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfImageUrls = CursorUtil.getColumnIndexOrThrow(_cursor, "imageUrls");
          final int _cursorIndexOfPricePerUnit = CursorUtil.getColumnIndexOrThrow(_cursor, "pricePerUnit");
          final int _cursorIndexOfUnit = CursorUtil.getColumnIndexOrThrow(_cursor, "unit");
          final int _cursorIndexOfMspPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "mspPrice");
          final int _cursorIndexOfAvailableStock = CursorUtil.getColumnIndexOrThrow(_cursor, "availableStock");
          final int _cursorIndexOfMaxPreOrderStock = CursorUtil.getColumnIndexOrThrow(_cursor, "maxPreOrderStock");
          final int _cursorIndexOfSeason = CursorUtil.getColumnIndexOrThrow(_cursor, "season");
          final int _cursorIndexOfHarvestMonth = CursorUtil.getColumnIndexOrThrow(_cursor, "harvestMonth");
          final int _cursorIndexOfCooperativeId = CursorUtil.getColumnIndexOrThrow(_cursor, "cooperativeId");
          final int _cursorIndexOfIsAvailable = CursorUtil.getColumnIndexOrThrow(_cursor, "isAvailable");
          final int _cursorIndexOfIsSynced = CursorUtil.getColumnIndexOrThrow(_cursor, "isSynced");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final ProductEntity _result;
          if (_cursor.moveToFirst()) {
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final String _tmpName;
            _tmpName = _cursor.getString(_cursorIndexOfName);
            final String _tmpNameKannada;
            _tmpNameKannada = _cursor.getString(_cursorIndexOfNameKannada);
            final String _tmpDescription;
            _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            final String _tmpDescriptionAudioUrl;
            _tmpDescriptionAudioUrl = _cursor.getString(_cursorIndexOfDescriptionAudioUrl);
            final String _tmpCategory;
            _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
            final String _tmpImageUrls;
            _tmpImageUrls = _cursor.getString(_cursorIndexOfImageUrls);
            final double _tmpPricePerUnit;
            _tmpPricePerUnit = _cursor.getDouble(_cursorIndexOfPricePerUnit);
            final String _tmpUnit;
            _tmpUnit = _cursor.getString(_cursorIndexOfUnit);
            final double _tmpMspPrice;
            _tmpMspPrice = _cursor.getDouble(_cursorIndexOfMspPrice);
            final int _tmpAvailableStock;
            _tmpAvailableStock = _cursor.getInt(_cursorIndexOfAvailableStock);
            final int _tmpMaxPreOrderStock;
            _tmpMaxPreOrderStock = _cursor.getInt(_cursorIndexOfMaxPreOrderStock);
            final String _tmpSeason;
            _tmpSeason = _cursor.getString(_cursorIndexOfSeason);
            final String _tmpHarvestMonth;
            _tmpHarvestMonth = _cursor.getString(_cursorIndexOfHarvestMonth);
            final String _tmpCooperativeId;
            _tmpCooperativeId = _cursor.getString(_cursorIndexOfCooperativeId);
            final boolean _tmpIsAvailable;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsAvailable);
            _tmpIsAvailable = _tmp != 0;
            final boolean _tmpIsSynced;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsSynced);
            _tmpIsSynced = _tmp_1 != 0;
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _result = new ProductEntity(_tmpId,_tmpName,_tmpNameKannada,_tmpDescription,_tmpDescriptionAudioUrl,_tmpCategory,_tmpImageUrls,_tmpPricePerUnit,_tmpUnit,_tmpMspPrice,_tmpAvailableStock,_tmpMaxPreOrderStock,_tmpSeason,_tmpHarvestMonth,_tmpCooperativeId,_tmpIsAvailable,_tmpIsSynced,_tmpCreatedAt);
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
  public Object getUnsyncedProducts(final Continuation<? super List<ProductEntity>> $completion) {
    final String _sql = "SELECT * FROM forest_products WHERE isSynced = 0";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<ProductEntity>>() {
      @Override
      @NonNull
      public List<ProductEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfNameKannada = CursorUtil.getColumnIndexOrThrow(_cursor, "nameKannada");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfDescriptionAudioUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "descriptionAudioUrl");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfImageUrls = CursorUtil.getColumnIndexOrThrow(_cursor, "imageUrls");
          final int _cursorIndexOfPricePerUnit = CursorUtil.getColumnIndexOrThrow(_cursor, "pricePerUnit");
          final int _cursorIndexOfUnit = CursorUtil.getColumnIndexOrThrow(_cursor, "unit");
          final int _cursorIndexOfMspPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "mspPrice");
          final int _cursorIndexOfAvailableStock = CursorUtil.getColumnIndexOrThrow(_cursor, "availableStock");
          final int _cursorIndexOfMaxPreOrderStock = CursorUtil.getColumnIndexOrThrow(_cursor, "maxPreOrderStock");
          final int _cursorIndexOfSeason = CursorUtil.getColumnIndexOrThrow(_cursor, "season");
          final int _cursorIndexOfHarvestMonth = CursorUtil.getColumnIndexOrThrow(_cursor, "harvestMonth");
          final int _cursorIndexOfCooperativeId = CursorUtil.getColumnIndexOrThrow(_cursor, "cooperativeId");
          final int _cursorIndexOfIsAvailable = CursorUtil.getColumnIndexOrThrow(_cursor, "isAvailable");
          final int _cursorIndexOfIsSynced = CursorUtil.getColumnIndexOrThrow(_cursor, "isSynced");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final List<ProductEntity> _result = new ArrayList<ProductEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ProductEntity _item;
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final String _tmpName;
            _tmpName = _cursor.getString(_cursorIndexOfName);
            final String _tmpNameKannada;
            _tmpNameKannada = _cursor.getString(_cursorIndexOfNameKannada);
            final String _tmpDescription;
            _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            final String _tmpDescriptionAudioUrl;
            _tmpDescriptionAudioUrl = _cursor.getString(_cursorIndexOfDescriptionAudioUrl);
            final String _tmpCategory;
            _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
            final String _tmpImageUrls;
            _tmpImageUrls = _cursor.getString(_cursorIndexOfImageUrls);
            final double _tmpPricePerUnit;
            _tmpPricePerUnit = _cursor.getDouble(_cursorIndexOfPricePerUnit);
            final String _tmpUnit;
            _tmpUnit = _cursor.getString(_cursorIndexOfUnit);
            final double _tmpMspPrice;
            _tmpMspPrice = _cursor.getDouble(_cursorIndexOfMspPrice);
            final int _tmpAvailableStock;
            _tmpAvailableStock = _cursor.getInt(_cursorIndexOfAvailableStock);
            final int _tmpMaxPreOrderStock;
            _tmpMaxPreOrderStock = _cursor.getInt(_cursorIndexOfMaxPreOrderStock);
            final String _tmpSeason;
            _tmpSeason = _cursor.getString(_cursorIndexOfSeason);
            final String _tmpHarvestMonth;
            _tmpHarvestMonth = _cursor.getString(_cursorIndexOfHarvestMonth);
            final String _tmpCooperativeId;
            _tmpCooperativeId = _cursor.getString(_cursorIndexOfCooperativeId);
            final boolean _tmpIsAvailable;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsAvailable);
            _tmpIsAvailable = _tmp != 0;
            final boolean _tmpIsSynced;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsSynced);
            _tmpIsSynced = _tmp_1 != 0;
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _item = new ProductEntity(_tmpId,_tmpName,_tmpNameKannada,_tmpDescription,_tmpDescriptionAudioUrl,_tmpCategory,_tmpImageUrls,_tmpPricePerUnit,_tmpUnit,_tmpMspPrice,_tmpAvailableStock,_tmpMaxPreOrderStock,_tmpSeason,_tmpHarvestMonth,_tmpCooperativeId,_tmpIsAvailable,_tmpIsSynced,_tmpCreatedAt);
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
  public Flow<List<ProductEntity>> getProductsByCooperative(final String coopId) {
    final String _sql = "SELECT * FROM forest_products WHERE cooperativeId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, coopId);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"forest_products"}, new Callable<List<ProductEntity>>() {
      @Override
      @NonNull
      public List<ProductEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfNameKannada = CursorUtil.getColumnIndexOrThrow(_cursor, "nameKannada");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfDescriptionAudioUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "descriptionAudioUrl");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfImageUrls = CursorUtil.getColumnIndexOrThrow(_cursor, "imageUrls");
          final int _cursorIndexOfPricePerUnit = CursorUtil.getColumnIndexOrThrow(_cursor, "pricePerUnit");
          final int _cursorIndexOfUnit = CursorUtil.getColumnIndexOrThrow(_cursor, "unit");
          final int _cursorIndexOfMspPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "mspPrice");
          final int _cursorIndexOfAvailableStock = CursorUtil.getColumnIndexOrThrow(_cursor, "availableStock");
          final int _cursorIndexOfMaxPreOrderStock = CursorUtil.getColumnIndexOrThrow(_cursor, "maxPreOrderStock");
          final int _cursorIndexOfSeason = CursorUtil.getColumnIndexOrThrow(_cursor, "season");
          final int _cursorIndexOfHarvestMonth = CursorUtil.getColumnIndexOrThrow(_cursor, "harvestMonth");
          final int _cursorIndexOfCooperativeId = CursorUtil.getColumnIndexOrThrow(_cursor, "cooperativeId");
          final int _cursorIndexOfIsAvailable = CursorUtil.getColumnIndexOrThrow(_cursor, "isAvailable");
          final int _cursorIndexOfIsSynced = CursorUtil.getColumnIndexOrThrow(_cursor, "isSynced");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final List<ProductEntity> _result = new ArrayList<ProductEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ProductEntity _item;
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final String _tmpName;
            _tmpName = _cursor.getString(_cursorIndexOfName);
            final String _tmpNameKannada;
            _tmpNameKannada = _cursor.getString(_cursorIndexOfNameKannada);
            final String _tmpDescription;
            _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            final String _tmpDescriptionAudioUrl;
            _tmpDescriptionAudioUrl = _cursor.getString(_cursorIndexOfDescriptionAudioUrl);
            final String _tmpCategory;
            _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
            final String _tmpImageUrls;
            _tmpImageUrls = _cursor.getString(_cursorIndexOfImageUrls);
            final double _tmpPricePerUnit;
            _tmpPricePerUnit = _cursor.getDouble(_cursorIndexOfPricePerUnit);
            final String _tmpUnit;
            _tmpUnit = _cursor.getString(_cursorIndexOfUnit);
            final double _tmpMspPrice;
            _tmpMspPrice = _cursor.getDouble(_cursorIndexOfMspPrice);
            final int _tmpAvailableStock;
            _tmpAvailableStock = _cursor.getInt(_cursorIndexOfAvailableStock);
            final int _tmpMaxPreOrderStock;
            _tmpMaxPreOrderStock = _cursor.getInt(_cursorIndexOfMaxPreOrderStock);
            final String _tmpSeason;
            _tmpSeason = _cursor.getString(_cursorIndexOfSeason);
            final String _tmpHarvestMonth;
            _tmpHarvestMonth = _cursor.getString(_cursorIndexOfHarvestMonth);
            final String _tmpCooperativeId;
            _tmpCooperativeId = _cursor.getString(_cursorIndexOfCooperativeId);
            final boolean _tmpIsAvailable;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsAvailable);
            _tmpIsAvailable = _tmp != 0;
            final boolean _tmpIsSynced;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsSynced);
            _tmpIsSynced = _tmp_1 != 0;
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _item = new ProductEntity(_tmpId,_tmpName,_tmpNameKannada,_tmpDescription,_tmpDescriptionAudioUrl,_tmpCategory,_tmpImageUrls,_tmpPricePerUnit,_tmpUnit,_tmpMspPrice,_tmpAvailableStock,_tmpMaxPreOrderStock,_tmpSeason,_tmpHarvestMonth,_tmpCooperativeId,_tmpIsAvailable,_tmpIsSynced,_tmpCreatedAt);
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
  public Object getAvailableStock(final String productId,
      final Continuation<? super Integer> $completion) {
    final String _sql = "SELECT availableStock FROM forest_products WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, productId);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<Integer>() {
      @Override
      @Nullable
      public Integer call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Integer _result;
          if (_cursor.moveToFirst()) {
            if (_cursor.isNull(0)) {
              _result = null;
            } else {
              _result = _cursor.getInt(0);
            }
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
  public Flow<List<ProductEntity>> searchProducts(final String query) {
    final String _sql = "SELECT * FROM forest_products WHERE name LIKE '%' || ? || '%' OR nameKannada LIKE '%' || ? || '%'";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindString(_argIndex, query);
    _argIndex = 2;
    _statement.bindString(_argIndex, query);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"forest_products"}, new Callable<List<ProductEntity>>() {
      @Override
      @NonNull
      public List<ProductEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfNameKannada = CursorUtil.getColumnIndexOrThrow(_cursor, "nameKannada");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfDescriptionAudioUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "descriptionAudioUrl");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfImageUrls = CursorUtil.getColumnIndexOrThrow(_cursor, "imageUrls");
          final int _cursorIndexOfPricePerUnit = CursorUtil.getColumnIndexOrThrow(_cursor, "pricePerUnit");
          final int _cursorIndexOfUnit = CursorUtil.getColumnIndexOrThrow(_cursor, "unit");
          final int _cursorIndexOfMspPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "mspPrice");
          final int _cursorIndexOfAvailableStock = CursorUtil.getColumnIndexOrThrow(_cursor, "availableStock");
          final int _cursorIndexOfMaxPreOrderStock = CursorUtil.getColumnIndexOrThrow(_cursor, "maxPreOrderStock");
          final int _cursorIndexOfSeason = CursorUtil.getColumnIndexOrThrow(_cursor, "season");
          final int _cursorIndexOfHarvestMonth = CursorUtil.getColumnIndexOrThrow(_cursor, "harvestMonth");
          final int _cursorIndexOfCooperativeId = CursorUtil.getColumnIndexOrThrow(_cursor, "cooperativeId");
          final int _cursorIndexOfIsAvailable = CursorUtil.getColumnIndexOrThrow(_cursor, "isAvailable");
          final int _cursorIndexOfIsSynced = CursorUtil.getColumnIndexOrThrow(_cursor, "isSynced");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final List<ProductEntity> _result = new ArrayList<ProductEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ProductEntity _item;
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final String _tmpName;
            _tmpName = _cursor.getString(_cursorIndexOfName);
            final String _tmpNameKannada;
            _tmpNameKannada = _cursor.getString(_cursorIndexOfNameKannada);
            final String _tmpDescription;
            _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            final String _tmpDescriptionAudioUrl;
            _tmpDescriptionAudioUrl = _cursor.getString(_cursorIndexOfDescriptionAudioUrl);
            final String _tmpCategory;
            _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
            final String _tmpImageUrls;
            _tmpImageUrls = _cursor.getString(_cursorIndexOfImageUrls);
            final double _tmpPricePerUnit;
            _tmpPricePerUnit = _cursor.getDouble(_cursorIndexOfPricePerUnit);
            final String _tmpUnit;
            _tmpUnit = _cursor.getString(_cursorIndexOfUnit);
            final double _tmpMspPrice;
            _tmpMspPrice = _cursor.getDouble(_cursorIndexOfMspPrice);
            final int _tmpAvailableStock;
            _tmpAvailableStock = _cursor.getInt(_cursorIndexOfAvailableStock);
            final int _tmpMaxPreOrderStock;
            _tmpMaxPreOrderStock = _cursor.getInt(_cursorIndexOfMaxPreOrderStock);
            final String _tmpSeason;
            _tmpSeason = _cursor.getString(_cursorIndexOfSeason);
            final String _tmpHarvestMonth;
            _tmpHarvestMonth = _cursor.getString(_cursorIndexOfHarvestMonth);
            final String _tmpCooperativeId;
            _tmpCooperativeId = _cursor.getString(_cursorIndexOfCooperativeId);
            final boolean _tmpIsAvailable;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsAvailable);
            _tmpIsAvailable = _tmp != 0;
            final boolean _tmpIsSynced;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsSynced);
            _tmpIsSynced = _tmp_1 != 0;
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _item = new ProductEntity(_tmpId,_tmpName,_tmpNameKannada,_tmpDescription,_tmpDescriptionAudioUrl,_tmpCategory,_tmpImageUrls,_tmpPricePerUnit,_tmpUnit,_tmpMspPrice,_tmpAvailableStock,_tmpMaxPreOrderStock,_tmpSeason,_tmpHarvestMonth,_tmpCooperativeId,_tmpIsAvailable,_tmpIsSynced,_tmpCreatedAt);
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
