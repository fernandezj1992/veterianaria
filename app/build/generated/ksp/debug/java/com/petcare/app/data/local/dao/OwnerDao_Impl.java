package com.petcare.app.data.local.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.LongSparseArray;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.RelationUtil;
import androidx.room.util.StringUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.petcare.app.data.local.db.Converters;
import com.petcare.app.data.local.entity.OwnerEntity;
import com.petcare.app.data.local.entity.PetEntity;
import com.petcare.app.data.local.relation.OwnerWithPets;
import com.petcare.app.model.enums.Sex;
import com.petcare.app.model.enums.Species;
import java.lang.Class;
import java.lang.Double;
import java.lang.Exception;
import java.lang.Integer;
import java.lang.Long;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.StringBuilder;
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
public final class OwnerDao_Impl implements OwnerDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<OwnerEntity> __insertionAdapterOfOwnerEntity;

  private final EntityDeletionOrUpdateAdapter<OwnerEntity> __deletionAdapterOfOwnerEntity;

  private final EntityDeletionOrUpdateAdapter<OwnerEntity> __updateAdapterOfOwnerEntity;

  private final SharedSQLiteStatement __preparedStmtOfDeleteById;

  private final Converters __converters = new Converters();

  public OwnerDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfOwnerEntity = new EntityInsertionAdapter<OwnerEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `owners` (`owner_id`,`first_name`,`last_name`,`phone`,`email`,`address`,`created_at`) VALUES (nullif(?, 0),?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final OwnerEntity entity) {
        statement.bindLong(1, entity.getOwnerId());
        statement.bindString(2, entity.getFirstName());
        statement.bindString(3, entity.getLastName());
        statement.bindString(4, entity.getPhone());
        if (entity.getEmail() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getEmail());
        }
        if (entity.getAddress() == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.getAddress());
        }
        statement.bindLong(7, entity.getCreatedAt());
      }
    };
    this.__deletionAdapterOfOwnerEntity = new EntityDeletionOrUpdateAdapter<OwnerEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `owners` WHERE `owner_id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final OwnerEntity entity) {
        statement.bindLong(1, entity.getOwnerId());
      }
    };
    this.__updateAdapterOfOwnerEntity = new EntityDeletionOrUpdateAdapter<OwnerEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `owners` SET `owner_id` = ?,`first_name` = ?,`last_name` = ?,`phone` = ?,`email` = ?,`address` = ?,`created_at` = ? WHERE `owner_id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final OwnerEntity entity) {
        statement.bindLong(1, entity.getOwnerId());
        statement.bindString(2, entity.getFirstName());
        statement.bindString(3, entity.getLastName());
        statement.bindString(4, entity.getPhone());
        if (entity.getEmail() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getEmail());
        }
        if (entity.getAddress() == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.getAddress());
        }
        statement.bindLong(7, entity.getCreatedAt());
        statement.bindLong(8, entity.getOwnerId());
      }
    };
    this.__preparedStmtOfDeleteById = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM owners WHERE owner_id = ?";
        return _query;
      }
    };
  }

  @Override
  public Object insert(final OwnerEntity owner, final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfOwnerEntity.insertAndReturnId(owner);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object delete(final OwnerEntity owner, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfOwnerEntity.handle(owner);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object update(final OwnerEntity owner, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfOwnerEntity.handle(owner);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteById(final long ownerId, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteById.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, ownerId);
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
          __preparedStmtOfDeleteById.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object getById(final long ownerId, final Continuation<? super OwnerEntity> $completion) {
    final String _sql = "SELECT * FROM owners WHERE owner_id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, ownerId);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<OwnerEntity>() {
      @Override
      @Nullable
      public OwnerEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfOwnerId = CursorUtil.getColumnIndexOrThrow(_cursor, "owner_id");
          final int _cursorIndexOfFirstName = CursorUtil.getColumnIndexOrThrow(_cursor, "first_name");
          final int _cursorIndexOfLastName = CursorUtil.getColumnIndexOrThrow(_cursor, "last_name");
          final int _cursorIndexOfPhone = CursorUtil.getColumnIndexOrThrow(_cursor, "phone");
          final int _cursorIndexOfEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "email");
          final int _cursorIndexOfAddress = CursorUtil.getColumnIndexOrThrow(_cursor, "address");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "created_at");
          final OwnerEntity _result;
          if (_cursor.moveToFirst()) {
            final long _tmpOwnerId;
            _tmpOwnerId = _cursor.getLong(_cursorIndexOfOwnerId);
            final String _tmpFirstName;
            _tmpFirstName = _cursor.getString(_cursorIndexOfFirstName);
            final String _tmpLastName;
            _tmpLastName = _cursor.getString(_cursorIndexOfLastName);
            final String _tmpPhone;
            _tmpPhone = _cursor.getString(_cursorIndexOfPhone);
            final String _tmpEmail;
            if (_cursor.isNull(_cursorIndexOfEmail)) {
              _tmpEmail = null;
            } else {
              _tmpEmail = _cursor.getString(_cursorIndexOfEmail);
            }
            final String _tmpAddress;
            if (_cursor.isNull(_cursorIndexOfAddress)) {
              _tmpAddress = null;
            } else {
              _tmpAddress = _cursor.getString(_cursorIndexOfAddress);
            }
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _result = new OwnerEntity(_tmpOwnerId,_tmpFirstName,_tmpLastName,_tmpPhone,_tmpEmail,_tmpAddress,_tmpCreatedAt);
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
  public Flow<OwnerEntity> getByIdFlow(final long ownerId) {
    final String _sql = "SELECT * FROM owners WHERE owner_id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, ownerId);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"owners"}, new Callable<OwnerEntity>() {
      @Override
      @Nullable
      public OwnerEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfOwnerId = CursorUtil.getColumnIndexOrThrow(_cursor, "owner_id");
          final int _cursorIndexOfFirstName = CursorUtil.getColumnIndexOrThrow(_cursor, "first_name");
          final int _cursorIndexOfLastName = CursorUtil.getColumnIndexOrThrow(_cursor, "last_name");
          final int _cursorIndexOfPhone = CursorUtil.getColumnIndexOrThrow(_cursor, "phone");
          final int _cursorIndexOfEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "email");
          final int _cursorIndexOfAddress = CursorUtil.getColumnIndexOrThrow(_cursor, "address");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "created_at");
          final OwnerEntity _result;
          if (_cursor.moveToFirst()) {
            final long _tmpOwnerId;
            _tmpOwnerId = _cursor.getLong(_cursorIndexOfOwnerId);
            final String _tmpFirstName;
            _tmpFirstName = _cursor.getString(_cursorIndexOfFirstName);
            final String _tmpLastName;
            _tmpLastName = _cursor.getString(_cursorIndexOfLastName);
            final String _tmpPhone;
            _tmpPhone = _cursor.getString(_cursorIndexOfPhone);
            final String _tmpEmail;
            if (_cursor.isNull(_cursorIndexOfEmail)) {
              _tmpEmail = null;
            } else {
              _tmpEmail = _cursor.getString(_cursorIndexOfEmail);
            }
            final String _tmpAddress;
            if (_cursor.isNull(_cursorIndexOfAddress)) {
              _tmpAddress = null;
            } else {
              _tmpAddress = _cursor.getString(_cursorIndexOfAddress);
            }
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _result = new OwnerEntity(_tmpOwnerId,_tmpFirstName,_tmpLastName,_tmpPhone,_tmpEmail,_tmpAddress,_tmpCreatedAt);
          } else {
            _result = null;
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
  public Flow<List<OwnerEntity>> getAllFlow() {
    final String _sql = "SELECT * FROM owners ORDER BY last_name ASC, first_name ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"owners"}, new Callable<List<OwnerEntity>>() {
      @Override
      @NonNull
      public List<OwnerEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfOwnerId = CursorUtil.getColumnIndexOrThrow(_cursor, "owner_id");
          final int _cursorIndexOfFirstName = CursorUtil.getColumnIndexOrThrow(_cursor, "first_name");
          final int _cursorIndexOfLastName = CursorUtil.getColumnIndexOrThrow(_cursor, "last_name");
          final int _cursorIndexOfPhone = CursorUtil.getColumnIndexOrThrow(_cursor, "phone");
          final int _cursorIndexOfEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "email");
          final int _cursorIndexOfAddress = CursorUtil.getColumnIndexOrThrow(_cursor, "address");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "created_at");
          final List<OwnerEntity> _result = new ArrayList<OwnerEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final OwnerEntity _item;
            final long _tmpOwnerId;
            _tmpOwnerId = _cursor.getLong(_cursorIndexOfOwnerId);
            final String _tmpFirstName;
            _tmpFirstName = _cursor.getString(_cursorIndexOfFirstName);
            final String _tmpLastName;
            _tmpLastName = _cursor.getString(_cursorIndexOfLastName);
            final String _tmpPhone;
            _tmpPhone = _cursor.getString(_cursorIndexOfPhone);
            final String _tmpEmail;
            if (_cursor.isNull(_cursorIndexOfEmail)) {
              _tmpEmail = null;
            } else {
              _tmpEmail = _cursor.getString(_cursorIndexOfEmail);
            }
            final String _tmpAddress;
            if (_cursor.isNull(_cursorIndexOfAddress)) {
              _tmpAddress = null;
            } else {
              _tmpAddress = _cursor.getString(_cursorIndexOfAddress);
            }
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _item = new OwnerEntity(_tmpOwnerId,_tmpFirstName,_tmpLastName,_tmpPhone,_tmpEmail,_tmpAddress,_tmpCreatedAt);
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
  public Flow<List<OwnerEntity>> searchFlow(final String query) {
    final String _sql = "\n"
            + "        SELECT * FROM owners\n"
            + "        WHERE first_name LIKE '%' || ? || '%'\n"
            + "           OR last_name  LIKE '%' || ? || '%'\n"
            + "           OR phone      LIKE '%' || ? || '%'\n"
            + "        ORDER BY last_name ASC, first_name ASC\n"
            + "    ";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 3);
    int _argIndex = 1;
    _statement.bindString(_argIndex, query);
    _argIndex = 2;
    _statement.bindString(_argIndex, query);
    _argIndex = 3;
    _statement.bindString(_argIndex, query);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"owners"}, new Callable<List<OwnerEntity>>() {
      @Override
      @NonNull
      public List<OwnerEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfOwnerId = CursorUtil.getColumnIndexOrThrow(_cursor, "owner_id");
          final int _cursorIndexOfFirstName = CursorUtil.getColumnIndexOrThrow(_cursor, "first_name");
          final int _cursorIndexOfLastName = CursorUtil.getColumnIndexOrThrow(_cursor, "last_name");
          final int _cursorIndexOfPhone = CursorUtil.getColumnIndexOrThrow(_cursor, "phone");
          final int _cursorIndexOfEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "email");
          final int _cursorIndexOfAddress = CursorUtil.getColumnIndexOrThrow(_cursor, "address");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "created_at");
          final List<OwnerEntity> _result = new ArrayList<OwnerEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final OwnerEntity _item;
            final long _tmpOwnerId;
            _tmpOwnerId = _cursor.getLong(_cursorIndexOfOwnerId);
            final String _tmpFirstName;
            _tmpFirstName = _cursor.getString(_cursorIndexOfFirstName);
            final String _tmpLastName;
            _tmpLastName = _cursor.getString(_cursorIndexOfLastName);
            final String _tmpPhone;
            _tmpPhone = _cursor.getString(_cursorIndexOfPhone);
            final String _tmpEmail;
            if (_cursor.isNull(_cursorIndexOfEmail)) {
              _tmpEmail = null;
            } else {
              _tmpEmail = _cursor.getString(_cursorIndexOfEmail);
            }
            final String _tmpAddress;
            if (_cursor.isNull(_cursorIndexOfAddress)) {
              _tmpAddress = null;
            } else {
              _tmpAddress = _cursor.getString(_cursorIndexOfAddress);
            }
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _item = new OwnerEntity(_tmpOwnerId,_tmpFirstName,_tmpLastName,_tmpPhone,_tmpEmail,_tmpAddress,_tmpCreatedAt);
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
  public Object getOwnerWithPets(final long ownerId,
      final Continuation<? super OwnerWithPets> $completion) {
    final String _sql = "SELECT * FROM owners WHERE owner_id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, ownerId);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, true, _cancellationSignal, new Callable<OwnerWithPets>() {
      @Override
      @Nullable
      public OwnerWithPets call() throws Exception {
        __db.beginTransaction();
        try {
          final Cursor _cursor = DBUtil.query(__db, _statement, true, null);
          try {
            final int _cursorIndexOfOwnerId = CursorUtil.getColumnIndexOrThrow(_cursor, "owner_id");
            final int _cursorIndexOfFirstName = CursorUtil.getColumnIndexOrThrow(_cursor, "first_name");
            final int _cursorIndexOfLastName = CursorUtil.getColumnIndexOrThrow(_cursor, "last_name");
            final int _cursorIndexOfPhone = CursorUtil.getColumnIndexOrThrow(_cursor, "phone");
            final int _cursorIndexOfEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "email");
            final int _cursorIndexOfAddress = CursorUtil.getColumnIndexOrThrow(_cursor, "address");
            final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "created_at");
            final LongSparseArray<ArrayList<PetEntity>> _collectionPets = new LongSparseArray<ArrayList<PetEntity>>();
            while (_cursor.moveToNext()) {
              final long _tmpKey;
              _tmpKey = _cursor.getLong(_cursorIndexOfOwnerId);
              if (!_collectionPets.containsKey(_tmpKey)) {
                _collectionPets.put(_tmpKey, new ArrayList<PetEntity>());
              }
            }
            _cursor.moveToPosition(-1);
            __fetchRelationshippetsAscomPetcareAppDataLocalEntityPetEntity(_collectionPets);
            final OwnerWithPets _result;
            if (_cursor.moveToFirst()) {
              final OwnerEntity _tmpOwner;
              final long _tmpOwnerId;
              _tmpOwnerId = _cursor.getLong(_cursorIndexOfOwnerId);
              final String _tmpFirstName;
              _tmpFirstName = _cursor.getString(_cursorIndexOfFirstName);
              final String _tmpLastName;
              _tmpLastName = _cursor.getString(_cursorIndexOfLastName);
              final String _tmpPhone;
              _tmpPhone = _cursor.getString(_cursorIndexOfPhone);
              final String _tmpEmail;
              if (_cursor.isNull(_cursorIndexOfEmail)) {
                _tmpEmail = null;
              } else {
                _tmpEmail = _cursor.getString(_cursorIndexOfEmail);
              }
              final String _tmpAddress;
              if (_cursor.isNull(_cursorIndexOfAddress)) {
                _tmpAddress = null;
              } else {
                _tmpAddress = _cursor.getString(_cursorIndexOfAddress);
              }
              final long _tmpCreatedAt;
              _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
              _tmpOwner = new OwnerEntity(_tmpOwnerId,_tmpFirstName,_tmpLastName,_tmpPhone,_tmpEmail,_tmpAddress,_tmpCreatedAt);
              final ArrayList<PetEntity> _tmpPetsCollection;
              final long _tmpKey_1;
              _tmpKey_1 = _cursor.getLong(_cursorIndexOfOwnerId);
              _tmpPetsCollection = _collectionPets.get(_tmpKey_1);
              _result = new OwnerWithPets(_tmpOwner,_tmpPetsCollection);
            } else {
              _result = null;
            }
            __db.setTransactionSuccessful();
            return _result;
          } finally {
            _cursor.close();
            _statement.release();
          }
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<OwnerWithPets>> getAllWithPetsFlow() {
    final String _sql = "SELECT * FROM owners ORDER BY last_name ASC, first_name ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, true, new String[] {"pets",
        "owners"}, new Callable<List<OwnerWithPets>>() {
      @Override
      @NonNull
      public List<OwnerWithPets> call() throws Exception {
        __db.beginTransaction();
        try {
          final Cursor _cursor = DBUtil.query(__db, _statement, true, null);
          try {
            final int _cursorIndexOfOwnerId = CursorUtil.getColumnIndexOrThrow(_cursor, "owner_id");
            final int _cursorIndexOfFirstName = CursorUtil.getColumnIndexOrThrow(_cursor, "first_name");
            final int _cursorIndexOfLastName = CursorUtil.getColumnIndexOrThrow(_cursor, "last_name");
            final int _cursorIndexOfPhone = CursorUtil.getColumnIndexOrThrow(_cursor, "phone");
            final int _cursorIndexOfEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "email");
            final int _cursorIndexOfAddress = CursorUtil.getColumnIndexOrThrow(_cursor, "address");
            final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "created_at");
            final LongSparseArray<ArrayList<PetEntity>> _collectionPets = new LongSparseArray<ArrayList<PetEntity>>();
            while (_cursor.moveToNext()) {
              final long _tmpKey;
              _tmpKey = _cursor.getLong(_cursorIndexOfOwnerId);
              if (!_collectionPets.containsKey(_tmpKey)) {
                _collectionPets.put(_tmpKey, new ArrayList<PetEntity>());
              }
            }
            _cursor.moveToPosition(-1);
            __fetchRelationshippetsAscomPetcareAppDataLocalEntityPetEntity(_collectionPets);
            final List<OwnerWithPets> _result = new ArrayList<OwnerWithPets>(_cursor.getCount());
            while (_cursor.moveToNext()) {
              final OwnerWithPets _item;
              final OwnerEntity _tmpOwner;
              final long _tmpOwnerId;
              _tmpOwnerId = _cursor.getLong(_cursorIndexOfOwnerId);
              final String _tmpFirstName;
              _tmpFirstName = _cursor.getString(_cursorIndexOfFirstName);
              final String _tmpLastName;
              _tmpLastName = _cursor.getString(_cursorIndexOfLastName);
              final String _tmpPhone;
              _tmpPhone = _cursor.getString(_cursorIndexOfPhone);
              final String _tmpEmail;
              if (_cursor.isNull(_cursorIndexOfEmail)) {
                _tmpEmail = null;
              } else {
                _tmpEmail = _cursor.getString(_cursorIndexOfEmail);
              }
              final String _tmpAddress;
              if (_cursor.isNull(_cursorIndexOfAddress)) {
                _tmpAddress = null;
              } else {
                _tmpAddress = _cursor.getString(_cursorIndexOfAddress);
              }
              final long _tmpCreatedAt;
              _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
              _tmpOwner = new OwnerEntity(_tmpOwnerId,_tmpFirstName,_tmpLastName,_tmpPhone,_tmpEmail,_tmpAddress,_tmpCreatedAt);
              final ArrayList<PetEntity> _tmpPetsCollection;
              final long _tmpKey_1;
              _tmpKey_1 = _cursor.getLong(_cursorIndexOfOwnerId);
              _tmpPetsCollection = _collectionPets.get(_tmpKey_1);
              _item = new OwnerWithPets(_tmpOwner,_tmpPetsCollection);
              _result.add(_item);
            }
            __db.setTransactionSuccessful();
            return _result;
          } finally {
            _cursor.close();
          }
        } finally {
          __db.endTransaction();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Flow<Integer> getCountFlow() {
    final String _sql = "SELECT COUNT(*) FROM owners";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"owners"}, new Callable<Integer>() {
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

  private void __fetchRelationshippetsAscomPetcareAppDataLocalEntityPetEntity(
      @NonNull final LongSparseArray<ArrayList<PetEntity>> _map) {
    if (_map.isEmpty()) {
      return;
    }
    if (_map.size() > RoomDatabase.MAX_BIND_PARAMETER_CNT) {
      RelationUtil.recursiveFetchLongSparseArray(_map, true, (map) -> {
        __fetchRelationshippetsAscomPetcareAppDataLocalEntityPetEntity(map);
        return Unit.INSTANCE;
      });
      return;
    }
    final StringBuilder _stringBuilder = StringUtil.newStringBuilder();
    _stringBuilder.append("SELECT `pet_id`,`owner_id`,`name`,`species`,`breed`,`date_of_birth`,`weight`,`sex`,`notes`,`created_at` FROM `pets` WHERE `owner_id` IN (");
    final int _inputSize = _map.size();
    StringUtil.appendPlaceholders(_stringBuilder, _inputSize);
    _stringBuilder.append(")");
    final String _sql = _stringBuilder.toString();
    final int _argCount = 0 + _inputSize;
    final RoomSQLiteQuery _stmt = RoomSQLiteQuery.acquire(_sql, _argCount);
    int _argIndex = 1;
    for (int i = 0; i < _map.size(); i++) {
      final long _item = _map.keyAt(i);
      _stmt.bindLong(_argIndex, _item);
      _argIndex++;
    }
    final Cursor _cursor = DBUtil.query(__db, _stmt, false, null);
    try {
      final int _itemKeyIndex = CursorUtil.getColumnIndex(_cursor, "owner_id");
      if (_itemKeyIndex == -1) {
        return;
      }
      final int _cursorIndexOfPetId = 0;
      final int _cursorIndexOfOwnerId = 1;
      final int _cursorIndexOfName = 2;
      final int _cursorIndexOfSpecies = 3;
      final int _cursorIndexOfBreed = 4;
      final int _cursorIndexOfDateOfBirth = 5;
      final int _cursorIndexOfWeight = 6;
      final int _cursorIndexOfSex = 7;
      final int _cursorIndexOfNotes = 8;
      final int _cursorIndexOfCreatedAt = 9;
      while (_cursor.moveToNext()) {
        final long _tmpKey;
        _tmpKey = _cursor.getLong(_itemKeyIndex);
        final ArrayList<PetEntity> _tmpRelation = _map.get(_tmpKey);
        if (_tmpRelation != null) {
          final PetEntity _item_1;
          final long _tmpPetId;
          _tmpPetId = _cursor.getLong(_cursorIndexOfPetId);
          final long _tmpOwnerId;
          _tmpOwnerId = _cursor.getLong(_cursorIndexOfOwnerId);
          final String _tmpName;
          _tmpName = _cursor.getString(_cursorIndexOfName);
          final Species _tmpSpecies;
          final String _tmp;
          _tmp = _cursor.getString(_cursorIndexOfSpecies);
          _tmpSpecies = __converters.toSpecies(_tmp);
          final String _tmpBreed;
          if (_cursor.isNull(_cursorIndexOfBreed)) {
            _tmpBreed = null;
          } else {
            _tmpBreed = _cursor.getString(_cursorIndexOfBreed);
          }
          final Long _tmpDateOfBirth;
          if (_cursor.isNull(_cursorIndexOfDateOfBirth)) {
            _tmpDateOfBirth = null;
          } else {
            _tmpDateOfBirth = _cursor.getLong(_cursorIndexOfDateOfBirth);
          }
          final Double _tmpWeight;
          if (_cursor.isNull(_cursorIndexOfWeight)) {
            _tmpWeight = null;
          } else {
            _tmpWeight = _cursor.getDouble(_cursorIndexOfWeight);
          }
          final Sex _tmpSex;
          final String _tmp_1;
          _tmp_1 = _cursor.getString(_cursorIndexOfSex);
          _tmpSex = __converters.toSex(_tmp_1);
          final String _tmpNotes;
          if (_cursor.isNull(_cursorIndexOfNotes)) {
            _tmpNotes = null;
          } else {
            _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
          }
          final long _tmpCreatedAt;
          _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
          _item_1 = new PetEntity(_tmpPetId,_tmpOwnerId,_tmpName,_tmpSpecies,_tmpBreed,_tmpDateOfBirth,_tmpWeight,_tmpSex,_tmpNotes,_tmpCreatedAt);
          _tmpRelation.add(_item_1);
        }
      }
    } finally {
      _cursor.close();
    }
  }
}
