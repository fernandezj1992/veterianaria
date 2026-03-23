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
import com.petcare.app.data.local.relation.PetWithOwner;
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
public final class PetDao_Impl implements PetDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<PetEntity> __insertionAdapterOfPetEntity;

  private final Converters __converters = new Converters();

  private final EntityDeletionOrUpdateAdapter<PetEntity> __deletionAdapterOfPetEntity;

  private final EntityDeletionOrUpdateAdapter<PetEntity> __updateAdapterOfPetEntity;

  private final SharedSQLiteStatement __preparedStmtOfDeleteById;

  public PetDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfPetEntity = new EntityInsertionAdapter<PetEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `pets` (`pet_id`,`owner_id`,`name`,`species`,`breed`,`date_of_birth`,`weight`,`sex`,`notes`,`created_at`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final PetEntity entity) {
        statement.bindLong(1, entity.getPetId());
        statement.bindLong(2, entity.getOwnerId());
        statement.bindString(3, entity.getName());
        final String _tmp = __converters.fromSpecies(entity.getSpecies());
        statement.bindString(4, _tmp);
        if (entity.getBreed() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getBreed());
        }
        if (entity.getDateOfBirth() == null) {
          statement.bindNull(6);
        } else {
          statement.bindLong(6, entity.getDateOfBirth());
        }
        if (entity.getWeight() == null) {
          statement.bindNull(7);
        } else {
          statement.bindDouble(7, entity.getWeight());
        }
        final String _tmp_1 = __converters.fromSex(entity.getSex());
        statement.bindString(8, _tmp_1);
        if (entity.getNotes() == null) {
          statement.bindNull(9);
        } else {
          statement.bindString(9, entity.getNotes());
        }
        statement.bindLong(10, entity.getCreatedAt());
      }
    };
    this.__deletionAdapterOfPetEntity = new EntityDeletionOrUpdateAdapter<PetEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `pets` WHERE `pet_id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final PetEntity entity) {
        statement.bindLong(1, entity.getPetId());
      }
    };
    this.__updateAdapterOfPetEntity = new EntityDeletionOrUpdateAdapter<PetEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `pets` SET `pet_id` = ?,`owner_id` = ?,`name` = ?,`species` = ?,`breed` = ?,`date_of_birth` = ?,`weight` = ?,`sex` = ?,`notes` = ?,`created_at` = ? WHERE `pet_id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final PetEntity entity) {
        statement.bindLong(1, entity.getPetId());
        statement.bindLong(2, entity.getOwnerId());
        statement.bindString(3, entity.getName());
        final String _tmp = __converters.fromSpecies(entity.getSpecies());
        statement.bindString(4, _tmp);
        if (entity.getBreed() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getBreed());
        }
        if (entity.getDateOfBirth() == null) {
          statement.bindNull(6);
        } else {
          statement.bindLong(6, entity.getDateOfBirth());
        }
        if (entity.getWeight() == null) {
          statement.bindNull(7);
        } else {
          statement.bindDouble(7, entity.getWeight());
        }
        final String _tmp_1 = __converters.fromSex(entity.getSex());
        statement.bindString(8, _tmp_1);
        if (entity.getNotes() == null) {
          statement.bindNull(9);
        } else {
          statement.bindString(9, entity.getNotes());
        }
        statement.bindLong(10, entity.getCreatedAt());
        statement.bindLong(11, entity.getPetId());
      }
    };
    this.__preparedStmtOfDeleteById = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM pets WHERE pet_id = ?";
        return _query;
      }
    };
  }

  @Override
  public Object insert(final PetEntity pet, final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfPetEntity.insertAndReturnId(pet);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object delete(final PetEntity pet, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfPetEntity.handle(pet);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object update(final PetEntity pet, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfPetEntity.handle(pet);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteById(final long petId, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteById.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, petId);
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
  public Object getById(final long petId, final Continuation<? super PetEntity> $completion) {
    final String _sql = "SELECT * FROM pets WHERE pet_id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, petId);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<PetEntity>() {
      @Override
      @Nullable
      public PetEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfPetId = CursorUtil.getColumnIndexOrThrow(_cursor, "pet_id");
          final int _cursorIndexOfOwnerId = CursorUtil.getColumnIndexOrThrow(_cursor, "owner_id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfSpecies = CursorUtil.getColumnIndexOrThrow(_cursor, "species");
          final int _cursorIndexOfBreed = CursorUtil.getColumnIndexOrThrow(_cursor, "breed");
          final int _cursorIndexOfDateOfBirth = CursorUtil.getColumnIndexOrThrow(_cursor, "date_of_birth");
          final int _cursorIndexOfWeight = CursorUtil.getColumnIndexOrThrow(_cursor, "weight");
          final int _cursorIndexOfSex = CursorUtil.getColumnIndexOrThrow(_cursor, "sex");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "created_at");
          final PetEntity _result;
          if (_cursor.moveToFirst()) {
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
            _result = new PetEntity(_tmpPetId,_tmpOwnerId,_tmpName,_tmpSpecies,_tmpBreed,_tmpDateOfBirth,_tmpWeight,_tmpSex,_tmpNotes,_tmpCreatedAt);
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
  public Flow<PetEntity> getByIdFlow(final long petId) {
    final String _sql = "SELECT * FROM pets WHERE pet_id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, petId);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"pets"}, new Callable<PetEntity>() {
      @Override
      @Nullable
      public PetEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfPetId = CursorUtil.getColumnIndexOrThrow(_cursor, "pet_id");
          final int _cursorIndexOfOwnerId = CursorUtil.getColumnIndexOrThrow(_cursor, "owner_id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfSpecies = CursorUtil.getColumnIndexOrThrow(_cursor, "species");
          final int _cursorIndexOfBreed = CursorUtil.getColumnIndexOrThrow(_cursor, "breed");
          final int _cursorIndexOfDateOfBirth = CursorUtil.getColumnIndexOrThrow(_cursor, "date_of_birth");
          final int _cursorIndexOfWeight = CursorUtil.getColumnIndexOrThrow(_cursor, "weight");
          final int _cursorIndexOfSex = CursorUtil.getColumnIndexOrThrow(_cursor, "sex");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "created_at");
          final PetEntity _result;
          if (_cursor.moveToFirst()) {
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
            _result = new PetEntity(_tmpPetId,_tmpOwnerId,_tmpName,_tmpSpecies,_tmpBreed,_tmpDateOfBirth,_tmpWeight,_tmpSex,_tmpNotes,_tmpCreatedAt);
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
  public Flow<List<PetEntity>> getAllFlow() {
    final String _sql = "SELECT * FROM pets ORDER BY name ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"pets"}, new Callable<List<PetEntity>>() {
      @Override
      @NonNull
      public List<PetEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfPetId = CursorUtil.getColumnIndexOrThrow(_cursor, "pet_id");
          final int _cursorIndexOfOwnerId = CursorUtil.getColumnIndexOrThrow(_cursor, "owner_id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfSpecies = CursorUtil.getColumnIndexOrThrow(_cursor, "species");
          final int _cursorIndexOfBreed = CursorUtil.getColumnIndexOrThrow(_cursor, "breed");
          final int _cursorIndexOfDateOfBirth = CursorUtil.getColumnIndexOrThrow(_cursor, "date_of_birth");
          final int _cursorIndexOfWeight = CursorUtil.getColumnIndexOrThrow(_cursor, "weight");
          final int _cursorIndexOfSex = CursorUtil.getColumnIndexOrThrow(_cursor, "sex");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "created_at");
          final List<PetEntity> _result = new ArrayList<PetEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final PetEntity _item;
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
            _item = new PetEntity(_tmpPetId,_tmpOwnerId,_tmpName,_tmpSpecies,_tmpBreed,_tmpDateOfBirth,_tmpWeight,_tmpSex,_tmpNotes,_tmpCreatedAt);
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
  public Flow<List<PetEntity>> getByOwnerIdFlow(final long ownerId) {
    final String _sql = "SELECT * FROM pets WHERE owner_id = ? ORDER BY name ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, ownerId);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"pets"}, new Callable<List<PetEntity>>() {
      @Override
      @NonNull
      public List<PetEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfPetId = CursorUtil.getColumnIndexOrThrow(_cursor, "pet_id");
          final int _cursorIndexOfOwnerId = CursorUtil.getColumnIndexOrThrow(_cursor, "owner_id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfSpecies = CursorUtil.getColumnIndexOrThrow(_cursor, "species");
          final int _cursorIndexOfBreed = CursorUtil.getColumnIndexOrThrow(_cursor, "breed");
          final int _cursorIndexOfDateOfBirth = CursorUtil.getColumnIndexOrThrow(_cursor, "date_of_birth");
          final int _cursorIndexOfWeight = CursorUtil.getColumnIndexOrThrow(_cursor, "weight");
          final int _cursorIndexOfSex = CursorUtil.getColumnIndexOrThrow(_cursor, "sex");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "created_at");
          final List<PetEntity> _result = new ArrayList<PetEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final PetEntity _item;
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
            _item = new PetEntity(_tmpPetId,_tmpOwnerId,_tmpName,_tmpSpecies,_tmpBreed,_tmpDateOfBirth,_tmpWeight,_tmpSex,_tmpNotes,_tmpCreatedAt);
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
  public Flow<List<PetEntity>> searchFlow(final String query) {
    final String _sql = "\n"
            + "        SELECT * FROM pets\n"
            + "        WHERE name LIKE '%' || ? || '%'\n"
            + "        ORDER BY name ASC\n"
            + "    ";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, query);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"pets"}, new Callable<List<PetEntity>>() {
      @Override
      @NonNull
      public List<PetEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfPetId = CursorUtil.getColumnIndexOrThrow(_cursor, "pet_id");
          final int _cursorIndexOfOwnerId = CursorUtil.getColumnIndexOrThrow(_cursor, "owner_id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfSpecies = CursorUtil.getColumnIndexOrThrow(_cursor, "species");
          final int _cursorIndexOfBreed = CursorUtil.getColumnIndexOrThrow(_cursor, "breed");
          final int _cursorIndexOfDateOfBirth = CursorUtil.getColumnIndexOrThrow(_cursor, "date_of_birth");
          final int _cursorIndexOfWeight = CursorUtil.getColumnIndexOrThrow(_cursor, "weight");
          final int _cursorIndexOfSex = CursorUtil.getColumnIndexOrThrow(_cursor, "sex");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "created_at");
          final List<PetEntity> _result = new ArrayList<PetEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final PetEntity _item;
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
            _item = new PetEntity(_tmpPetId,_tmpOwnerId,_tmpName,_tmpSpecies,_tmpBreed,_tmpDateOfBirth,_tmpWeight,_tmpSex,_tmpNotes,_tmpCreatedAt);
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
  public Flow<List<PetWithOwner>> getAllWithOwnerFlow() {
    final String _sql = "SELECT * FROM pets ORDER BY name ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, true, new String[] {"owners",
        "pets"}, new Callable<List<PetWithOwner>>() {
      @Override
      @NonNull
      public List<PetWithOwner> call() throws Exception {
        __db.beginTransaction();
        try {
          final Cursor _cursor = DBUtil.query(__db, _statement, true, null);
          try {
            final int _cursorIndexOfPetId = CursorUtil.getColumnIndexOrThrow(_cursor, "pet_id");
            final int _cursorIndexOfOwnerId = CursorUtil.getColumnIndexOrThrow(_cursor, "owner_id");
            final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
            final int _cursorIndexOfSpecies = CursorUtil.getColumnIndexOrThrow(_cursor, "species");
            final int _cursorIndexOfBreed = CursorUtil.getColumnIndexOrThrow(_cursor, "breed");
            final int _cursorIndexOfDateOfBirth = CursorUtil.getColumnIndexOrThrow(_cursor, "date_of_birth");
            final int _cursorIndexOfWeight = CursorUtil.getColumnIndexOrThrow(_cursor, "weight");
            final int _cursorIndexOfSex = CursorUtil.getColumnIndexOrThrow(_cursor, "sex");
            final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
            final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "created_at");
            final LongSparseArray<OwnerEntity> _collectionOwner = new LongSparseArray<OwnerEntity>();
            while (_cursor.moveToNext()) {
              final long _tmpKey;
              _tmpKey = _cursor.getLong(_cursorIndexOfOwnerId);
              _collectionOwner.put(_tmpKey, null);
            }
            _cursor.moveToPosition(-1);
            __fetchRelationshipownersAscomPetcareAppDataLocalEntityOwnerEntity(_collectionOwner);
            final List<PetWithOwner> _result = new ArrayList<PetWithOwner>(_cursor.getCount());
            while (_cursor.moveToNext()) {
              final PetWithOwner _item;
              final PetEntity _tmpPet;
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
              _tmpPet = new PetEntity(_tmpPetId,_tmpOwnerId,_tmpName,_tmpSpecies,_tmpBreed,_tmpDateOfBirth,_tmpWeight,_tmpSex,_tmpNotes,_tmpCreatedAt);
              final OwnerEntity _tmpOwner;
              final long _tmpKey_1;
              _tmpKey_1 = _cursor.getLong(_cursorIndexOfOwnerId);
              _tmpOwner = _collectionOwner.get(_tmpKey_1);
              _item = new PetWithOwner(_tmpPet,_tmpOwner);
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
  public Object getWithOwner(final long petId,
      final Continuation<? super PetWithOwner> $completion) {
    final String _sql = "SELECT * FROM pets WHERE pet_id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, petId);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, true, _cancellationSignal, new Callable<PetWithOwner>() {
      @Override
      @Nullable
      public PetWithOwner call() throws Exception {
        __db.beginTransaction();
        try {
          final Cursor _cursor = DBUtil.query(__db, _statement, true, null);
          try {
            final int _cursorIndexOfPetId = CursorUtil.getColumnIndexOrThrow(_cursor, "pet_id");
            final int _cursorIndexOfOwnerId = CursorUtil.getColumnIndexOrThrow(_cursor, "owner_id");
            final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
            final int _cursorIndexOfSpecies = CursorUtil.getColumnIndexOrThrow(_cursor, "species");
            final int _cursorIndexOfBreed = CursorUtil.getColumnIndexOrThrow(_cursor, "breed");
            final int _cursorIndexOfDateOfBirth = CursorUtil.getColumnIndexOrThrow(_cursor, "date_of_birth");
            final int _cursorIndexOfWeight = CursorUtil.getColumnIndexOrThrow(_cursor, "weight");
            final int _cursorIndexOfSex = CursorUtil.getColumnIndexOrThrow(_cursor, "sex");
            final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
            final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "created_at");
            final LongSparseArray<OwnerEntity> _collectionOwner = new LongSparseArray<OwnerEntity>();
            while (_cursor.moveToNext()) {
              final long _tmpKey;
              _tmpKey = _cursor.getLong(_cursorIndexOfOwnerId);
              _collectionOwner.put(_tmpKey, null);
            }
            _cursor.moveToPosition(-1);
            __fetchRelationshipownersAscomPetcareAppDataLocalEntityOwnerEntity(_collectionOwner);
            final PetWithOwner _result;
            if (_cursor.moveToFirst()) {
              final PetEntity _tmpPet;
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
              _tmpPet = new PetEntity(_tmpPetId,_tmpOwnerId,_tmpName,_tmpSpecies,_tmpBreed,_tmpDateOfBirth,_tmpWeight,_tmpSex,_tmpNotes,_tmpCreatedAt);
              final OwnerEntity _tmpOwner;
              final long _tmpKey_1;
              _tmpKey_1 = _cursor.getLong(_cursorIndexOfOwnerId);
              _tmpOwner = _collectionOwner.get(_tmpKey_1);
              _result = new PetWithOwner(_tmpPet,_tmpOwner);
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
  public Flow<Integer> getCountFlow() {
    final String _sql = "SELECT COUNT(*) FROM pets";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"pets"}, new Callable<Integer>() {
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

  private void __fetchRelationshipownersAscomPetcareAppDataLocalEntityOwnerEntity(
      @NonNull final LongSparseArray<OwnerEntity> _map) {
    if (_map.isEmpty()) {
      return;
    }
    if (_map.size() > RoomDatabase.MAX_BIND_PARAMETER_CNT) {
      RelationUtil.recursiveFetchLongSparseArray(_map, false, (map) -> {
        __fetchRelationshipownersAscomPetcareAppDataLocalEntityOwnerEntity(map);
        return Unit.INSTANCE;
      });
      return;
    }
    final StringBuilder _stringBuilder = StringUtil.newStringBuilder();
    _stringBuilder.append("SELECT `owner_id`,`first_name`,`last_name`,`phone`,`email`,`address`,`created_at` FROM `owners` WHERE `owner_id` IN (");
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
      final int _cursorIndexOfOwnerId = 0;
      final int _cursorIndexOfFirstName = 1;
      final int _cursorIndexOfLastName = 2;
      final int _cursorIndexOfPhone = 3;
      final int _cursorIndexOfEmail = 4;
      final int _cursorIndexOfAddress = 5;
      final int _cursorIndexOfCreatedAt = 6;
      while (_cursor.moveToNext()) {
        final long _tmpKey;
        _tmpKey = _cursor.getLong(_itemKeyIndex);
        if (_map.containsKey(_tmpKey)) {
          final OwnerEntity _item_1;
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
          _item_1 = new OwnerEntity(_tmpOwnerId,_tmpFirstName,_tmpLastName,_tmpPhone,_tmpEmail,_tmpAddress,_tmpCreatedAt);
          _map.put(_tmpKey, _item_1);
        }
      }
    } finally {
      _cursor.close();
    }
  }
}
