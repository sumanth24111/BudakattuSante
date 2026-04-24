package com.budakattusante.data.local;

import androidx.annotation.NonNull;
import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomOpenHelper;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import com.budakattusante.data.local.dao.MspInfoDao;
import com.budakattusante.data.local.dao.MspInfoDao_Impl;
import com.budakattusante.data.local.dao.PreOrderDao;
import com.budakattusante.data.local.dao.PreOrderDao_Impl;
import com.budakattusante.data.local.dao.ProductDao;
import com.budakattusante.data.local.dao.ProductDao_Impl;
import com.budakattusante.data.local.dao.SupplyLogDao;
import com.budakattusante.data.local.dao.SupplyLogDao_Impl;
import com.budakattusante.data.local.dao.TribalFamilyDao;
import com.budakattusante.data.local.dao.TribalFamilyDao_Impl;
import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class BudakattuDatabase_Impl extends BudakattuDatabase {
  private volatile ProductDao _productDao;

  private volatile PreOrderDao _preOrderDao;

  private volatile SupplyLogDao _supplyLogDao;

  private volatile TribalFamilyDao _tribalFamilyDao;

  private volatile MspInfoDao _mspInfoDao;

  @Override
  @NonNull
  protected SupportSQLiteOpenHelper createOpenHelper(@NonNull final DatabaseConfiguration config) {
    final SupportSQLiteOpenHelper.Callback _openCallback = new RoomOpenHelper(config, new RoomOpenHelper.Delegate(3) {
      @Override
      public void createAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS `forest_products` (`id` TEXT NOT NULL, `name` TEXT NOT NULL, `nameKannada` TEXT NOT NULL, `description` TEXT NOT NULL, `descriptionAudioUrl` TEXT NOT NULL, `category` TEXT NOT NULL, `imageUrls` TEXT NOT NULL, `pricePerUnit` REAL NOT NULL, `unit` TEXT NOT NULL, `mspPrice` REAL NOT NULL, `availableStock` INTEGER NOT NULL, `maxPreOrderStock` INTEGER NOT NULL, `season` TEXT NOT NULL, `harvestMonth` TEXT NOT NULL, `cooperativeId` TEXT NOT NULL, `isAvailable` INTEGER NOT NULL, `isSynced` INTEGER NOT NULL, `createdAt` INTEGER NOT NULL, PRIMARY KEY(`id`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `pre_orders` (`id` TEXT NOT NULL, `productId` TEXT NOT NULL, `productName` TEXT NOT NULL, `buyerId` TEXT NOT NULL, `buyerName` TEXT NOT NULL, `buyerPhone` TEXT NOT NULL, `buyerAddress` TEXT NOT NULL, `quantityOrdered` INTEGER NOT NULL, `pricePerUnit` REAL NOT NULL, `totalAmount` REAL NOT NULL, `status` TEXT NOT NULL, `isSynced` INTEGER NOT NULL, `createdAt` INTEGER NOT NULL, `expectedDelivery` INTEGER, `cooperativeId` TEXT NOT NULL, `rejectionReason` TEXT NOT NULL, PRIMARY KEY(`id`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `supply_logs` (`id` TEXT NOT NULL, `productId` TEXT NOT NULL, `productName` TEXT NOT NULL, `familyId` TEXT NOT NULL, `familyName` TEXT NOT NULL, `familyVillage` TEXT NOT NULL, `quantitySupplied` REAL NOT NULL, `unit` TEXT NOT NULL, `pricePerUnit` REAL NOT NULL, `totalPaid` REAL NOT NULL, `paymentStatus` TEXT NOT NULL, `batchNumber` TEXT NOT NULL, `harvestDate` INTEGER NOT NULL, `cooperativeId` TEXT NOT NULL, `isSynced` INTEGER NOT NULL, `notes` TEXT NOT NULL, PRIMARY KEY(`id`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `tribal_families` (`id` TEXT NOT NULL, `name` TEXT NOT NULL, `headName` TEXT NOT NULL, `village` TEXT NOT NULL, `phone` TEXT NOT NULL, `cooperativeId` TEXT NOT NULL, `totalEarnings` REAL NOT NULL, `supplyCount` INTEGER NOT NULL, PRIMARY KEY(`id`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `msp_info` (`id` TEXT NOT NULL, `productName` TEXT NOT NULL, `category` TEXT NOT NULL, `mspPrice` REAL NOT NULL, `unit` TEXT NOT NULL, `effectiveYear` TEXT NOT NULL, `state` TEXT NOT NULL, `issuedBy` TEXT NOT NULL, PRIMARY KEY(`id`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '642f152015b4ba3f3ae1d15b909973af')");
      }

      @Override
      public void dropAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("DROP TABLE IF EXISTS `forest_products`");
        db.execSQL("DROP TABLE IF EXISTS `pre_orders`");
        db.execSQL("DROP TABLE IF EXISTS `supply_logs`");
        db.execSQL("DROP TABLE IF EXISTS `tribal_families`");
        db.execSQL("DROP TABLE IF EXISTS `msp_info`");
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onDestructiveMigration(db);
          }
        }
      }

      @Override
      public void onCreate(@NonNull final SupportSQLiteDatabase db) {
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onCreate(db);
          }
        }
      }

      @Override
      public void onOpen(@NonNull final SupportSQLiteDatabase db) {
        mDatabase = db;
        internalInitInvalidationTracker(db);
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onOpen(db);
          }
        }
      }

      @Override
      public void onPreMigrate(@NonNull final SupportSQLiteDatabase db) {
        DBUtil.dropFtsSyncTriggers(db);
      }

      @Override
      public void onPostMigrate(@NonNull final SupportSQLiteDatabase db) {
      }

      @Override
      @NonNull
      public RoomOpenHelper.ValidationResult onValidateSchema(
          @NonNull final SupportSQLiteDatabase db) {
        final HashMap<String, TableInfo.Column> _columnsForestProducts = new HashMap<String, TableInfo.Column>(18);
        _columnsForestProducts.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsForestProducts.put("name", new TableInfo.Column("name", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsForestProducts.put("nameKannada", new TableInfo.Column("nameKannada", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsForestProducts.put("description", new TableInfo.Column("description", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsForestProducts.put("descriptionAudioUrl", new TableInfo.Column("descriptionAudioUrl", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsForestProducts.put("category", new TableInfo.Column("category", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsForestProducts.put("imageUrls", new TableInfo.Column("imageUrls", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsForestProducts.put("pricePerUnit", new TableInfo.Column("pricePerUnit", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsForestProducts.put("unit", new TableInfo.Column("unit", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsForestProducts.put("mspPrice", new TableInfo.Column("mspPrice", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsForestProducts.put("availableStock", new TableInfo.Column("availableStock", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsForestProducts.put("maxPreOrderStock", new TableInfo.Column("maxPreOrderStock", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsForestProducts.put("season", new TableInfo.Column("season", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsForestProducts.put("harvestMonth", new TableInfo.Column("harvestMonth", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsForestProducts.put("cooperativeId", new TableInfo.Column("cooperativeId", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsForestProducts.put("isAvailable", new TableInfo.Column("isAvailable", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsForestProducts.put("isSynced", new TableInfo.Column("isSynced", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsForestProducts.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysForestProducts = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesForestProducts = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoForestProducts = new TableInfo("forest_products", _columnsForestProducts, _foreignKeysForestProducts, _indicesForestProducts);
        final TableInfo _existingForestProducts = TableInfo.read(db, "forest_products");
        if (!_infoForestProducts.equals(_existingForestProducts)) {
          return new RoomOpenHelper.ValidationResult(false, "forest_products(com.budakattusante.data.local.entities.ProductEntity).\n"
                  + " Expected:\n" + _infoForestProducts + "\n"
                  + " Found:\n" + _existingForestProducts);
        }
        final HashMap<String, TableInfo.Column> _columnsPreOrders = new HashMap<String, TableInfo.Column>(16);
        _columnsPreOrders.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPreOrders.put("productId", new TableInfo.Column("productId", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPreOrders.put("productName", new TableInfo.Column("productName", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPreOrders.put("buyerId", new TableInfo.Column("buyerId", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPreOrders.put("buyerName", new TableInfo.Column("buyerName", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPreOrders.put("buyerPhone", new TableInfo.Column("buyerPhone", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPreOrders.put("buyerAddress", new TableInfo.Column("buyerAddress", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPreOrders.put("quantityOrdered", new TableInfo.Column("quantityOrdered", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPreOrders.put("pricePerUnit", new TableInfo.Column("pricePerUnit", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPreOrders.put("totalAmount", new TableInfo.Column("totalAmount", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPreOrders.put("status", new TableInfo.Column("status", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPreOrders.put("isSynced", new TableInfo.Column("isSynced", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPreOrders.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPreOrders.put("expectedDelivery", new TableInfo.Column("expectedDelivery", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPreOrders.put("cooperativeId", new TableInfo.Column("cooperativeId", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPreOrders.put("rejectionReason", new TableInfo.Column("rejectionReason", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysPreOrders = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesPreOrders = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoPreOrders = new TableInfo("pre_orders", _columnsPreOrders, _foreignKeysPreOrders, _indicesPreOrders);
        final TableInfo _existingPreOrders = TableInfo.read(db, "pre_orders");
        if (!_infoPreOrders.equals(_existingPreOrders)) {
          return new RoomOpenHelper.ValidationResult(false, "pre_orders(com.budakattusante.data.local.entities.PreOrderEntity).\n"
                  + " Expected:\n" + _infoPreOrders + "\n"
                  + " Found:\n" + _existingPreOrders);
        }
        final HashMap<String, TableInfo.Column> _columnsSupplyLogs = new HashMap<String, TableInfo.Column>(16);
        _columnsSupplyLogs.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSupplyLogs.put("productId", new TableInfo.Column("productId", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSupplyLogs.put("productName", new TableInfo.Column("productName", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSupplyLogs.put("familyId", new TableInfo.Column("familyId", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSupplyLogs.put("familyName", new TableInfo.Column("familyName", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSupplyLogs.put("familyVillage", new TableInfo.Column("familyVillage", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSupplyLogs.put("quantitySupplied", new TableInfo.Column("quantitySupplied", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSupplyLogs.put("unit", new TableInfo.Column("unit", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSupplyLogs.put("pricePerUnit", new TableInfo.Column("pricePerUnit", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSupplyLogs.put("totalPaid", new TableInfo.Column("totalPaid", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSupplyLogs.put("paymentStatus", new TableInfo.Column("paymentStatus", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSupplyLogs.put("batchNumber", new TableInfo.Column("batchNumber", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSupplyLogs.put("harvestDate", new TableInfo.Column("harvestDate", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSupplyLogs.put("cooperativeId", new TableInfo.Column("cooperativeId", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSupplyLogs.put("isSynced", new TableInfo.Column("isSynced", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSupplyLogs.put("notes", new TableInfo.Column("notes", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysSupplyLogs = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesSupplyLogs = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoSupplyLogs = new TableInfo("supply_logs", _columnsSupplyLogs, _foreignKeysSupplyLogs, _indicesSupplyLogs);
        final TableInfo _existingSupplyLogs = TableInfo.read(db, "supply_logs");
        if (!_infoSupplyLogs.equals(_existingSupplyLogs)) {
          return new RoomOpenHelper.ValidationResult(false, "supply_logs(com.budakattusante.data.local.entities.SupplyLogEntity).\n"
                  + " Expected:\n" + _infoSupplyLogs + "\n"
                  + " Found:\n" + _existingSupplyLogs);
        }
        final HashMap<String, TableInfo.Column> _columnsTribalFamilies = new HashMap<String, TableInfo.Column>(8);
        _columnsTribalFamilies.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTribalFamilies.put("name", new TableInfo.Column("name", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTribalFamilies.put("headName", new TableInfo.Column("headName", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTribalFamilies.put("village", new TableInfo.Column("village", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTribalFamilies.put("phone", new TableInfo.Column("phone", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTribalFamilies.put("cooperativeId", new TableInfo.Column("cooperativeId", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTribalFamilies.put("totalEarnings", new TableInfo.Column("totalEarnings", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTribalFamilies.put("supplyCount", new TableInfo.Column("supplyCount", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysTribalFamilies = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesTribalFamilies = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoTribalFamilies = new TableInfo("tribal_families", _columnsTribalFamilies, _foreignKeysTribalFamilies, _indicesTribalFamilies);
        final TableInfo _existingTribalFamilies = TableInfo.read(db, "tribal_families");
        if (!_infoTribalFamilies.equals(_existingTribalFamilies)) {
          return new RoomOpenHelper.ValidationResult(false, "tribal_families(com.budakattusante.data.local.entities.TribalFamilyEntity).\n"
                  + " Expected:\n" + _infoTribalFamilies + "\n"
                  + " Found:\n" + _existingTribalFamilies);
        }
        final HashMap<String, TableInfo.Column> _columnsMspInfo = new HashMap<String, TableInfo.Column>(8);
        _columnsMspInfo.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMspInfo.put("productName", new TableInfo.Column("productName", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMspInfo.put("category", new TableInfo.Column("category", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMspInfo.put("mspPrice", new TableInfo.Column("mspPrice", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMspInfo.put("unit", new TableInfo.Column("unit", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMspInfo.put("effectiveYear", new TableInfo.Column("effectiveYear", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMspInfo.put("state", new TableInfo.Column("state", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMspInfo.put("issuedBy", new TableInfo.Column("issuedBy", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysMspInfo = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesMspInfo = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoMspInfo = new TableInfo("msp_info", _columnsMspInfo, _foreignKeysMspInfo, _indicesMspInfo);
        final TableInfo _existingMspInfo = TableInfo.read(db, "msp_info");
        if (!_infoMspInfo.equals(_existingMspInfo)) {
          return new RoomOpenHelper.ValidationResult(false, "msp_info(com.budakattusante.data.local.entities.MspInfoEntity).\n"
                  + " Expected:\n" + _infoMspInfo + "\n"
                  + " Found:\n" + _existingMspInfo);
        }
        return new RoomOpenHelper.ValidationResult(true, null);
      }
    }, "642f152015b4ba3f3ae1d15b909973af", "f5543551768f3428e24ff5807b5f839b");
    final SupportSQLiteOpenHelper.Configuration _sqliteConfig = SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(_openCallback).build();
    final SupportSQLiteOpenHelper _helper = config.sqliteOpenHelperFactory.create(_sqliteConfig);
    return _helper;
  }

  @Override
  @NonNull
  protected InvalidationTracker createInvalidationTracker() {
    final HashMap<String, String> _shadowTablesMap = new HashMap<String, String>(0);
    final HashMap<String, Set<String>> _viewTables = new HashMap<String, Set<String>>(0);
    return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "forest_products","pre_orders","supply_logs","tribal_families","msp_info");
  }

  @Override
  public void clearAllTables() {
    super.assertNotMainThread();
    final SupportSQLiteDatabase _db = super.getOpenHelper().getWritableDatabase();
    try {
      super.beginTransaction();
      _db.execSQL("DELETE FROM `forest_products`");
      _db.execSQL("DELETE FROM `pre_orders`");
      _db.execSQL("DELETE FROM `supply_logs`");
      _db.execSQL("DELETE FROM `tribal_families`");
      _db.execSQL("DELETE FROM `msp_info`");
      super.setTransactionSuccessful();
    } finally {
      super.endTransaction();
      _db.query("PRAGMA wal_checkpoint(FULL)").close();
      if (!_db.inTransaction()) {
        _db.execSQL("VACUUM");
      }
    }
  }

  @Override
  @NonNull
  protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
    final HashMap<Class<?>, List<Class<?>>> _typeConvertersMap = new HashMap<Class<?>, List<Class<?>>>();
    _typeConvertersMap.put(ProductDao.class, ProductDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(PreOrderDao.class, PreOrderDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(SupplyLogDao.class, SupplyLogDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(TribalFamilyDao.class, TribalFamilyDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(MspInfoDao.class, MspInfoDao_Impl.getRequiredConverters());
    return _typeConvertersMap;
  }

  @Override
  @NonNull
  public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
    final HashSet<Class<? extends AutoMigrationSpec>> _autoMigrationSpecsSet = new HashSet<Class<? extends AutoMigrationSpec>>();
    return _autoMigrationSpecsSet;
  }

  @Override
  @NonNull
  public List<Migration> getAutoMigrations(
      @NonNull final Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> autoMigrationSpecs) {
    final List<Migration> _autoMigrations = new ArrayList<Migration>();
    return _autoMigrations;
  }

  @Override
  public ProductDao productDao() {
    if (_productDao != null) {
      return _productDao;
    } else {
      synchronized(this) {
        if(_productDao == null) {
          _productDao = new ProductDao_Impl(this);
        }
        return _productDao;
      }
    }
  }

  @Override
  public PreOrderDao preOrderDao() {
    if (_preOrderDao != null) {
      return _preOrderDao;
    } else {
      synchronized(this) {
        if(_preOrderDao == null) {
          _preOrderDao = new PreOrderDao_Impl(this);
        }
        return _preOrderDao;
      }
    }
  }

  @Override
  public SupplyLogDao supplyLogDao() {
    if (_supplyLogDao != null) {
      return _supplyLogDao;
    } else {
      synchronized(this) {
        if(_supplyLogDao == null) {
          _supplyLogDao = new SupplyLogDao_Impl(this);
        }
        return _supplyLogDao;
      }
    }
  }

  @Override
  public TribalFamilyDao tribalFamilyDao() {
    if (_tribalFamilyDao != null) {
      return _tribalFamilyDao;
    } else {
      synchronized(this) {
        if(_tribalFamilyDao == null) {
          _tribalFamilyDao = new TribalFamilyDao_Impl(this);
        }
        return _tribalFamilyDao;
      }
    }
  }

  @Override
  public MspInfoDao mspInfoDao() {
    if (_mspInfoDao != null) {
      return _mspInfoDao;
    } else {
      synchronized(this) {
        if(_mspInfoDao == null) {
          _mspInfoDao = new MspInfoDao_Impl(this);
        }
        return _mspInfoDao;
      }
    }
  }
}
