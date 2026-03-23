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
import com.petcare.app.data.local.entity.AppointmentEntity;
import com.petcare.app.data.local.entity.OwnerEntity;
import com.petcare.app.data.local.entity.PetEntity;
import com.petcare.app.data.local.entity.ServiceEntity;
import com.petcare.app.data.local.relation.AppointmentWithDetails;
import com.petcare.app.model.enums.AppointmentStatus;
import com.petcare.app.model.enums.ServiceCategory;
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
public final class AppointmentDao_Impl implements AppointmentDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<AppointmentEntity> __insertionAdapterOfAppointmentEntity;

  private final Converters __converters = new Converters();

  private final EntityDeletionOrUpdateAdapter<AppointmentEntity> __updateAdapterOfAppointmentEntity;

  private final SharedSQLiteStatement __preparedStmtOfUpdateStatus;

  private final SharedSQLiteStatement __preparedStmtOfDeleteById;

  public AppointmentDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfAppointmentEntity = new EntityInsertionAdapter<AppointmentEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `appointments` (`appointment_id`,`pet_id`,`owner_id`,`service_id`,`date_time`,`end_date_time`,`status`,`notes`,`created_at`,`updated_at`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final AppointmentEntity entity) {
        statement.bindLong(1, entity.getAppointmentId());
        statement.bindLong(2, entity.getPetId());
        statement.bindLong(3, entity.getOwnerId());
        statement.bindLong(4, entity.getServiceId());
        statement.bindLong(5, entity.getDateTime());
        statement.bindLong(6, entity.getEndDateTime());
        final String _tmp = __converters.fromAppointmentStatus(entity.getStatus());
        statement.bindString(7, _tmp);
        if (entity.getNotes() == null) {
          statement.bindNull(8);
        } else {
          statement.bindString(8, entity.getNotes());
        }
        statement.bindLong(9, entity.getCreatedAt());
        statement.bindLong(10, entity.getUpdatedAt());
      }
    };
    this.__updateAdapterOfAppointmentEntity = new EntityDeletionOrUpdateAdapter<AppointmentEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `appointments` SET `appointment_id` = ?,`pet_id` = ?,`owner_id` = ?,`service_id` = ?,`date_time` = ?,`end_date_time` = ?,`status` = ?,`notes` = ?,`created_at` = ?,`updated_at` = ? WHERE `appointment_id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final AppointmentEntity entity) {
        statement.bindLong(1, entity.getAppointmentId());
        statement.bindLong(2, entity.getPetId());
        statement.bindLong(3, entity.getOwnerId());
        statement.bindLong(4, entity.getServiceId());
        statement.bindLong(5, entity.getDateTime());
        statement.bindLong(6, entity.getEndDateTime());
        final String _tmp = __converters.fromAppointmentStatus(entity.getStatus());
        statement.bindString(7, _tmp);
        if (entity.getNotes() == null) {
          statement.bindNull(8);
        } else {
          statement.bindString(8, entity.getNotes());
        }
        statement.bindLong(9, entity.getCreatedAt());
        statement.bindLong(10, entity.getUpdatedAt());
        statement.bindLong(11, entity.getAppointmentId());
      }
    };
    this.__preparedStmtOfUpdateStatus = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE appointments SET status = ?, updated_at = ? WHERE appointment_id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteById = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM appointments WHERE appointment_id = ?";
        return _query;
      }
    };
  }

  @Override
  public Object insert(final AppointmentEntity appointment,
      final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfAppointmentEntity.insertAndReturnId(appointment);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object update(final AppointmentEntity appointment,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfAppointmentEntity.handle(appointment);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateStatus(final long appointmentId, final AppointmentStatus status,
      final long updatedAt, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateStatus.acquire();
        int _argIndex = 1;
        final String _tmp = __converters.fromAppointmentStatus(status);
        _stmt.bindString(_argIndex, _tmp);
        _argIndex = 2;
        _stmt.bindLong(_argIndex, updatedAt);
        _argIndex = 3;
        _stmt.bindLong(_argIndex, appointmentId);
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
          __preparedStmtOfUpdateStatus.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteById(final long appointmentId, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteById.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, appointmentId);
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
  public Object getWithDetails(final long appointmentId,
      final Continuation<? super AppointmentWithDetails> $completion) {
    final String _sql = "SELECT * FROM appointments WHERE appointment_id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, appointmentId);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, true, _cancellationSignal, new Callable<AppointmentWithDetails>() {
      @Override
      @Nullable
      public AppointmentWithDetails call() throws Exception {
        __db.beginTransaction();
        try {
          final Cursor _cursor = DBUtil.query(__db, _statement, true, null);
          try {
            final int _cursorIndexOfAppointmentId = CursorUtil.getColumnIndexOrThrow(_cursor, "appointment_id");
            final int _cursorIndexOfPetId = CursorUtil.getColumnIndexOrThrow(_cursor, "pet_id");
            final int _cursorIndexOfOwnerId = CursorUtil.getColumnIndexOrThrow(_cursor, "owner_id");
            final int _cursorIndexOfServiceId = CursorUtil.getColumnIndexOrThrow(_cursor, "service_id");
            final int _cursorIndexOfDateTime = CursorUtil.getColumnIndexOrThrow(_cursor, "date_time");
            final int _cursorIndexOfEndDateTime = CursorUtil.getColumnIndexOrThrow(_cursor, "end_date_time");
            final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
            final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
            final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "created_at");
            final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updated_at");
            final LongSparseArray<PetEntity> _collectionPet = new LongSparseArray<PetEntity>();
            final LongSparseArray<OwnerEntity> _collectionOwner = new LongSparseArray<OwnerEntity>();
            final LongSparseArray<ServiceEntity> _collectionService = new LongSparseArray<ServiceEntity>();
            while (_cursor.moveToNext()) {
              final long _tmpKey;
              _tmpKey = _cursor.getLong(_cursorIndexOfPetId);
              _collectionPet.put(_tmpKey, null);
              final long _tmpKey_1;
              _tmpKey_1 = _cursor.getLong(_cursorIndexOfOwnerId);
              _collectionOwner.put(_tmpKey_1, null);
              final long _tmpKey_2;
              _tmpKey_2 = _cursor.getLong(_cursorIndexOfServiceId);
              _collectionService.put(_tmpKey_2, null);
            }
            _cursor.moveToPosition(-1);
            __fetchRelationshippetsAscomPetcareAppDataLocalEntityPetEntity(_collectionPet);
            __fetchRelationshipownersAscomPetcareAppDataLocalEntityOwnerEntity(_collectionOwner);
            __fetchRelationshipservicesAscomPetcareAppDataLocalEntityServiceEntity(_collectionService);
            final AppointmentWithDetails _result;
            if (_cursor.moveToFirst()) {
              final AppointmentEntity _tmpAppointment;
              final long _tmpAppointmentId;
              _tmpAppointmentId = _cursor.getLong(_cursorIndexOfAppointmentId);
              final long _tmpPetId;
              _tmpPetId = _cursor.getLong(_cursorIndexOfPetId);
              final long _tmpOwnerId;
              _tmpOwnerId = _cursor.getLong(_cursorIndexOfOwnerId);
              final long _tmpServiceId;
              _tmpServiceId = _cursor.getLong(_cursorIndexOfServiceId);
              final long _tmpDateTime;
              _tmpDateTime = _cursor.getLong(_cursorIndexOfDateTime);
              final long _tmpEndDateTime;
              _tmpEndDateTime = _cursor.getLong(_cursorIndexOfEndDateTime);
              final AppointmentStatus _tmpStatus;
              final String _tmp;
              _tmp = _cursor.getString(_cursorIndexOfStatus);
              _tmpStatus = __converters.toAppointmentStatus(_tmp);
              final String _tmpNotes;
              if (_cursor.isNull(_cursorIndexOfNotes)) {
                _tmpNotes = null;
              } else {
                _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
              }
              final long _tmpCreatedAt;
              _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
              final long _tmpUpdatedAt;
              _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
              _tmpAppointment = new AppointmentEntity(_tmpAppointmentId,_tmpPetId,_tmpOwnerId,_tmpServiceId,_tmpDateTime,_tmpEndDateTime,_tmpStatus,_tmpNotes,_tmpCreatedAt,_tmpUpdatedAt);
              final PetEntity _tmpPet;
              final long _tmpKey_3;
              _tmpKey_3 = _cursor.getLong(_cursorIndexOfPetId);
              _tmpPet = _collectionPet.get(_tmpKey_3);
              final OwnerEntity _tmpOwner;
              final long _tmpKey_4;
              _tmpKey_4 = _cursor.getLong(_cursorIndexOfOwnerId);
              _tmpOwner = _collectionOwner.get(_tmpKey_4);
              final ServiceEntity _tmpService;
              final long _tmpKey_5;
              _tmpKey_5 = _cursor.getLong(_cursorIndexOfServiceId);
              _tmpService = _collectionService.get(_tmpKey_5);
              _result = new AppointmentWithDetails(_tmpAppointment,_tmpPet,_tmpOwner,_tmpService);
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
  public Flow<AppointmentWithDetails> getWithDetailsFlow(final long appointmentId) {
    final String _sql = "SELECT * FROM appointments WHERE appointment_id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, appointmentId);
    return CoroutinesRoom.createFlow(__db, true, new String[] {"pets", "owners", "services",
        "appointments"}, new Callable<AppointmentWithDetails>() {
      @Override
      @Nullable
      public AppointmentWithDetails call() throws Exception {
        __db.beginTransaction();
        try {
          final Cursor _cursor = DBUtil.query(__db, _statement, true, null);
          try {
            final int _cursorIndexOfAppointmentId = CursorUtil.getColumnIndexOrThrow(_cursor, "appointment_id");
            final int _cursorIndexOfPetId = CursorUtil.getColumnIndexOrThrow(_cursor, "pet_id");
            final int _cursorIndexOfOwnerId = CursorUtil.getColumnIndexOrThrow(_cursor, "owner_id");
            final int _cursorIndexOfServiceId = CursorUtil.getColumnIndexOrThrow(_cursor, "service_id");
            final int _cursorIndexOfDateTime = CursorUtil.getColumnIndexOrThrow(_cursor, "date_time");
            final int _cursorIndexOfEndDateTime = CursorUtil.getColumnIndexOrThrow(_cursor, "end_date_time");
            final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
            final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
            final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "created_at");
            final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updated_at");
            final LongSparseArray<PetEntity> _collectionPet = new LongSparseArray<PetEntity>();
            final LongSparseArray<OwnerEntity> _collectionOwner = new LongSparseArray<OwnerEntity>();
            final LongSparseArray<ServiceEntity> _collectionService = new LongSparseArray<ServiceEntity>();
            while (_cursor.moveToNext()) {
              final long _tmpKey;
              _tmpKey = _cursor.getLong(_cursorIndexOfPetId);
              _collectionPet.put(_tmpKey, null);
              final long _tmpKey_1;
              _tmpKey_1 = _cursor.getLong(_cursorIndexOfOwnerId);
              _collectionOwner.put(_tmpKey_1, null);
              final long _tmpKey_2;
              _tmpKey_2 = _cursor.getLong(_cursorIndexOfServiceId);
              _collectionService.put(_tmpKey_2, null);
            }
            _cursor.moveToPosition(-1);
            __fetchRelationshippetsAscomPetcareAppDataLocalEntityPetEntity(_collectionPet);
            __fetchRelationshipownersAscomPetcareAppDataLocalEntityOwnerEntity(_collectionOwner);
            __fetchRelationshipservicesAscomPetcareAppDataLocalEntityServiceEntity(_collectionService);
            final AppointmentWithDetails _result;
            if (_cursor.moveToFirst()) {
              final AppointmentEntity _tmpAppointment;
              final long _tmpAppointmentId;
              _tmpAppointmentId = _cursor.getLong(_cursorIndexOfAppointmentId);
              final long _tmpPetId;
              _tmpPetId = _cursor.getLong(_cursorIndexOfPetId);
              final long _tmpOwnerId;
              _tmpOwnerId = _cursor.getLong(_cursorIndexOfOwnerId);
              final long _tmpServiceId;
              _tmpServiceId = _cursor.getLong(_cursorIndexOfServiceId);
              final long _tmpDateTime;
              _tmpDateTime = _cursor.getLong(_cursorIndexOfDateTime);
              final long _tmpEndDateTime;
              _tmpEndDateTime = _cursor.getLong(_cursorIndexOfEndDateTime);
              final AppointmentStatus _tmpStatus;
              final String _tmp;
              _tmp = _cursor.getString(_cursorIndexOfStatus);
              _tmpStatus = __converters.toAppointmentStatus(_tmp);
              final String _tmpNotes;
              if (_cursor.isNull(_cursorIndexOfNotes)) {
                _tmpNotes = null;
              } else {
                _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
              }
              final long _tmpCreatedAt;
              _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
              final long _tmpUpdatedAt;
              _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
              _tmpAppointment = new AppointmentEntity(_tmpAppointmentId,_tmpPetId,_tmpOwnerId,_tmpServiceId,_tmpDateTime,_tmpEndDateTime,_tmpStatus,_tmpNotes,_tmpCreatedAt,_tmpUpdatedAt);
              final PetEntity _tmpPet;
              final long _tmpKey_3;
              _tmpKey_3 = _cursor.getLong(_cursorIndexOfPetId);
              _tmpPet = _collectionPet.get(_tmpKey_3);
              final OwnerEntity _tmpOwner;
              final long _tmpKey_4;
              _tmpKey_4 = _cursor.getLong(_cursorIndexOfOwnerId);
              _tmpOwner = _collectionOwner.get(_tmpKey_4);
              final ServiceEntity _tmpService;
              final long _tmpKey_5;
              _tmpKey_5 = _cursor.getLong(_cursorIndexOfServiceId);
              _tmpService = _collectionService.get(_tmpKey_5);
              _result = new AppointmentWithDetails(_tmpAppointment,_tmpPet,_tmpOwner,_tmpService);
            } else {
              _result = null;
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
  public Flow<List<AppointmentWithDetails>> getUpcomingFlow(final long now) {
    final String _sql = "\n"
            + "        SELECT * FROM appointments\n"
            + "        WHERE date_time >= ? AND status IN ('SCHEDULED', 'CONFIRMED')\n"
            + "        ORDER BY date_time ASC\n"
            + "    ";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, now);
    return CoroutinesRoom.createFlow(__db, true, new String[] {"pets", "owners", "services",
        "appointments"}, new Callable<List<AppointmentWithDetails>>() {
      @Override
      @NonNull
      public List<AppointmentWithDetails> call() throws Exception {
        __db.beginTransaction();
        try {
          final Cursor _cursor = DBUtil.query(__db, _statement, true, null);
          try {
            final int _cursorIndexOfAppointmentId = CursorUtil.getColumnIndexOrThrow(_cursor, "appointment_id");
            final int _cursorIndexOfPetId = CursorUtil.getColumnIndexOrThrow(_cursor, "pet_id");
            final int _cursorIndexOfOwnerId = CursorUtil.getColumnIndexOrThrow(_cursor, "owner_id");
            final int _cursorIndexOfServiceId = CursorUtil.getColumnIndexOrThrow(_cursor, "service_id");
            final int _cursorIndexOfDateTime = CursorUtil.getColumnIndexOrThrow(_cursor, "date_time");
            final int _cursorIndexOfEndDateTime = CursorUtil.getColumnIndexOrThrow(_cursor, "end_date_time");
            final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
            final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
            final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "created_at");
            final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updated_at");
            final LongSparseArray<PetEntity> _collectionPet = new LongSparseArray<PetEntity>();
            final LongSparseArray<OwnerEntity> _collectionOwner = new LongSparseArray<OwnerEntity>();
            final LongSparseArray<ServiceEntity> _collectionService = new LongSparseArray<ServiceEntity>();
            while (_cursor.moveToNext()) {
              final long _tmpKey;
              _tmpKey = _cursor.getLong(_cursorIndexOfPetId);
              _collectionPet.put(_tmpKey, null);
              final long _tmpKey_1;
              _tmpKey_1 = _cursor.getLong(_cursorIndexOfOwnerId);
              _collectionOwner.put(_tmpKey_1, null);
              final long _tmpKey_2;
              _tmpKey_2 = _cursor.getLong(_cursorIndexOfServiceId);
              _collectionService.put(_tmpKey_2, null);
            }
            _cursor.moveToPosition(-1);
            __fetchRelationshippetsAscomPetcareAppDataLocalEntityPetEntity(_collectionPet);
            __fetchRelationshipownersAscomPetcareAppDataLocalEntityOwnerEntity(_collectionOwner);
            __fetchRelationshipservicesAscomPetcareAppDataLocalEntityServiceEntity(_collectionService);
            final List<AppointmentWithDetails> _result = new ArrayList<AppointmentWithDetails>(_cursor.getCount());
            while (_cursor.moveToNext()) {
              final AppointmentWithDetails _item;
              final AppointmentEntity _tmpAppointment;
              final long _tmpAppointmentId;
              _tmpAppointmentId = _cursor.getLong(_cursorIndexOfAppointmentId);
              final long _tmpPetId;
              _tmpPetId = _cursor.getLong(_cursorIndexOfPetId);
              final long _tmpOwnerId;
              _tmpOwnerId = _cursor.getLong(_cursorIndexOfOwnerId);
              final long _tmpServiceId;
              _tmpServiceId = _cursor.getLong(_cursorIndexOfServiceId);
              final long _tmpDateTime;
              _tmpDateTime = _cursor.getLong(_cursorIndexOfDateTime);
              final long _tmpEndDateTime;
              _tmpEndDateTime = _cursor.getLong(_cursorIndexOfEndDateTime);
              final AppointmentStatus _tmpStatus;
              final String _tmp;
              _tmp = _cursor.getString(_cursorIndexOfStatus);
              _tmpStatus = __converters.toAppointmentStatus(_tmp);
              final String _tmpNotes;
              if (_cursor.isNull(_cursorIndexOfNotes)) {
                _tmpNotes = null;
              } else {
                _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
              }
              final long _tmpCreatedAt;
              _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
              final long _tmpUpdatedAt;
              _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
              _tmpAppointment = new AppointmentEntity(_tmpAppointmentId,_tmpPetId,_tmpOwnerId,_tmpServiceId,_tmpDateTime,_tmpEndDateTime,_tmpStatus,_tmpNotes,_tmpCreatedAt,_tmpUpdatedAt);
              final PetEntity _tmpPet;
              final long _tmpKey_3;
              _tmpKey_3 = _cursor.getLong(_cursorIndexOfPetId);
              _tmpPet = _collectionPet.get(_tmpKey_3);
              final OwnerEntity _tmpOwner;
              final long _tmpKey_4;
              _tmpKey_4 = _cursor.getLong(_cursorIndexOfOwnerId);
              _tmpOwner = _collectionOwner.get(_tmpKey_4);
              final ServiceEntity _tmpService;
              final long _tmpKey_5;
              _tmpKey_5 = _cursor.getLong(_cursorIndexOfServiceId);
              _tmpService = _collectionService.get(_tmpKey_5);
              _item = new AppointmentWithDetails(_tmpAppointment,_tmpPet,_tmpOwner,_tmpService);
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
  public Flow<List<AppointmentWithDetails>> getUpcomingLimitedFlow(final long now,
      final int limit) {
    final String _sql = "\n"
            + "        SELECT * FROM appointments\n"
            + "        WHERE date_time >= ? AND status IN ('SCHEDULED', 'CONFIRMED')\n"
            + "        ORDER BY date_time ASC\n"
            + "        LIMIT ?\n"
            + "    ";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, now);
    _argIndex = 2;
    _statement.bindLong(_argIndex, limit);
    return CoroutinesRoom.createFlow(__db, true, new String[] {"pets", "owners", "services",
        "appointments"}, new Callable<List<AppointmentWithDetails>>() {
      @Override
      @NonNull
      public List<AppointmentWithDetails> call() throws Exception {
        __db.beginTransaction();
        try {
          final Cursor _cursor = DBUtil.query(__db, _statement, true, null);
          try {
            final int _cursorIndexOfAppointmentId = CursorUtil.getColumnIndexOrThrow(_cursor, "appointment_id");
            final int _cursorIndexOfPetId = CursorUtil.getColumnIndexOrThrow(_cursor, "pet_id");
            final int _cursorIndexOfOwnerId = CursorUtil.getColumnIndexOrThrow(_cursor, "owner_id");
            final int _cursorIndexOfServiceId = CursorUtil.getColumnIndexOrThrow(_cursor, "service_id");
            final int _cursorIndexOfDateTime = CursorUtil.getColumnIndexOrThrow(_cursor, "date_time");
            final int _cursorIndexOfEndDateTime = CursorUtil.getColumnIndexOrThrow(_cursor, "end_date_time");
            final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
            final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
            final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "created_at");
            final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updated_at");
            final LongSparseArray<PetEntity> _collectionPet = new LongSparseArray<PetEntity>();
            final LongSparseArray<OwnerEntity> _collectionOwner = new LongSparseArray<OwnerEntity>();
            final LongSparseArray<ServiceEntity> _collectionService = new LongSparseArray<ServiceEntity>();
            while (_cursor.moveToNext()) {
              final long _tmpKey;
              _tmpKey = _cursor.getLong(_cursorIndexOfPetId);
              _collectionPet.put(_tmpKey, null);
              final long _tmpKey_1;
              _tmpKey_1 = _cursor.getLong(_cursorIndexOfOwnerId);
              _collectionOwner.put(_tmpKey_1, null);
              final long _tmpKey_2;
              _tmpKey_2 = _cursor.getLong(_cursorIndexOfServiceId);
              _collectionService.put(_tmpKey_2, null);
            }
            _cursor.moveToPosition(-1);
            __fetchRelationshippetsAscomPetcareAppDataLocalEntityPetEntity(_collectionPet);
            __fetchRelationshipownersAscomPetcareAppDataLocalEntityOwnerEntity(_collectionOwner);
            __fetchRelationshipservicesAscomPetcareAppDataLocalEntityServiceEntity(_collectionService);
            final List<AppointmentWithDetails> _result = new ArrayList<AppointmentWithDetails>(_cursor.getCount());
            while (_cursor.moveToNext()) {
              final AppointmentWithDetails _item;
              final AppointmentEntity _tmpAppointment;
              final long _tmpAppointmentId;
              _tmpAppointmentId = _cursor.getLong(_cursorIndexOfAppointmentId);
              final long _tmpPetId;
              _tmpPetId = _cursor.getLong(_cursorIndexOfPetId);
              final long _tmpOwnerId;
              _tmpOwnerId = _cursor.getLong(_cursorIndexOfOwnerId);
              final long _tmpServiceId;
              _tmpServiceId = _cursor.getLong(_cursorIndexOfServiceId);
              final long _tmpDateTime;
              _tmpDateTime = _cursor.getLong(_cursorIndexOfDateTime);
              final long _tmpEndDateTime;
              _tmpEndDateTime = _cursor.getLong(_cursorIndexOfEndDateTime);
              final AppointmentStatus _tmpStatus;
              final String _tmp;
              _tmp = _cursor.getString(_cursorIndexOfStatus);
              _tmpStatus = __converters.toAppointmentStatus(_tmp);
              final String _tmpNotes;
              if (_cursor.isNull(_cursorIndexOfNotes)) {
                _tmpNotes = null;
              } else {
                _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
              }
              final long _tmpCreatedAt;
              _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
              final long _tmpUpdatedAt;
              _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
              _tmpAppointment = new AppointmentEntity(_tmpAppointmentId,_tmpPetId,_tmpOwnerId,_tmpServiceId,_tmpDateTime,_tmpEndDateTime,_tmpStatus,_tmpNotes,_tmpCreatedAt,_tmpUpdatedAt);
              final PetEntity _tmpPet;
              final long _tmpKey_3;
              _tmpKey_3 = _cursor.getLong(_cursorIndexOfPetId);
              _tmpPet = _collectionPet.get(_tmpKey_3);
              final OwnerEntity _tmpOwner;
              final long _tmpKey_4;
              _tmpKey_4 = _cursor.getLong(_cursorIndexOfOwnerId);
              _tmpOwner = _collectionOwner.get(_tmpKey_4);
              final ServiceEntity _tmpService;
              final long _tmpKey_5;
              _tmpKey_5 = _cursor.getLong(_cursorIndexOfServiceId);
              _tmpService = _collectionService.get(_tmpKey_5);
              _item = new AppointmentWithDetails(_tmpAppointment,_tmpPet,_tmpOwner,_tmpService);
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
  public Flow<List<AppointmentWithDetails>> getPastFlow(final long now) {
    final String _sql = "\n"
            + "        SELECT * FROM appointments\n"
            + "        WHERE status IN ('COMPLETED', 'CANCELLED', 'NO_SHOW')\n"
            + "           OR (date_time < ? AND status NOT IN ('SCHEDULED', 'CONFIRMED'))\n"
            + "        ORDER BY date_time DESC\n"
            + "    ";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, now);
    return CoroutinesRoom.createFlow(__db, true, new String[] {"pets", "owners", "services",
        "appointments"}, new Callable<List<AppointmentWithDetails>>() {
      @Override
      @NonNull
      public List<AppointmentWithDetails> call() throws Exception {
        __db.beginTransaction();
        try {
          final Cursor _cursor = DBUtil.query(__db, _statement, true, null);
          try {
            final int _cursorIndexOfAppointmentId = CursorUtil.getColumnIndexOrThrow(_cursor, "appointment_id");
            final int _cursorIndexOfPetId = CursorUtil.getColumnIndexOrThrow(_cursor, "pet_id");
            final int _cursorIndexOfOwnerId = CursorUtil.getColumnIndexOrThrow(_cursor, "owner_id");
            final int _cursorIndexOfServiceId = CursorUtil.getColumnIndexOrThrow(_cursor, "service_id");
            final int _cursorIndexOfDateTime = CursorUtil.getColumnIndexOrThrow(_cursor, "date_time");
            final int _cursorIndexOfEndDateTime = CursorUtil.getColumnIndexOrThrow(_cursor, "end_date_time");
            final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
            final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
            final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "created_at");
            final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updated_at");
            final LongSparseArray<PetEntity> _collectionPet = new LongSparseArray<PetEntity>();
            final LongSparseArray<OwnerEntity> _collectionOwner = new LongSparseArray<OwnerEntity>();
            final LongSparseArray<ServiceEntity> _collectionService = new LongSparseArray<ServiceEntity>();
            while (_cursor.moveToNext()) {
              final long _tmpKey;
              _tmpKey = _cursor.getLong(_cursorIndexOfPetId);
              _collectionPet.put(_tmpKey, null);
              final long _tmpKey_1;
              _tmpKey_1 = _cursor.getLong(_cursorIndexOfOwnerId);
              _collectionOwner.put(_tmpKey_1, null);
              final long _tmpKey_2;
              _tmpKey_2 = _cursor.getLong(_cursorIndexOfServiceId);
              _collectionService.put(_tmpKey_2, null);
            }
            _cursor.moveToPosition(-1);
            __fetchRelationshippetsAscomPetcareAppDataLocalEntityPetEntity(_collectionPet);
            __fetchRelationshipownersAscomPetcareAppDataLocalEntityOwnerEntity(_collectionOwner);
            __fetchRelationshipservicesAscomPetcareAppDataLocalEntityServiceEntity(_collectionService);
            final List<AppointmentWithDetails> _result = new ArrayList<AppointmentWithDetails>(_cursor.getCount());
            while (_cursor.moveToNext()) {
              final AppointmentWithDetails _item;
              final AppointmentEntity _tmpAppointment;
              final long _tmpAppointmentId;
              _tmpAppointmentId = _cursor.getLong(_cursorIndexOfAppointmentId);
              final long _tmpPetId;
              _tmpPetId = _cursor.getLong(_cursorIndexOfPetId);
              final long _tmpOwnerId;
              _tmpOwnerId = _cursor.getLong(_cursorIndexOfOwnerId);
              final long _tmpServiceId;
              _tmpServiceId = _cursor.getLong(_cursorIndexOfServiceId);
              final long _tmpDateTime;
              _tmpDateTime = _cursor.getLong(_cursorIndexOfDateTime);
              final long _tmpEndDateTime;
              _tmpEndDateTime = _cursor.getLong(_cursorIndexOfEndDateTime);
              final AppointmentStatus _tmpStatus;
              final String _tmp;
              _tmp = _cursor.getString(_cursorIndexOfStatus);
              _tmpStatus = __converters.toAppointmentStatus(_tmp);
              final String _tmpNotes;
              if (_cursor.isNull(_cursorIndexOfNotes)) {
                _tmpNotes = null;
              } else {
                _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
              }
              final long _tmpCreatedAt;
              _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
              final long _tmpUpdatedAt;
              _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
              _tmpAppointment = new AppointmentEntity(_tmpAppointmentId,_tmpPetId,_tmpOwnerId,_tmpServiceId,_tmpDateTime,_tmpEndDateTime,_tmpStatus,_tmpNotes,_tmpCreatedAt,_tmpUpdatedAt);
              final PetEntity _tmpPet;
              final long _tmpKey_3;
              _tmpKey_3 = _cursor.getLong(_cursorIndexOfPetId);
              _tmpPet = _collectionPet.get(_tmpKey_3);
              final OwnerEntity _tmpOwner;
              final long _tmpKey_4;
              _tmpKey_4 = _cursor.getLong(_cursorIndexOfOwnerId);
              _tmpOwner = _collectionOwner.get(_tmpKey_4);
              final ServiceEntity _tmpService;
              final long _tmpKey_5;
              _tmpKey_5 = _cursor.getLong(_cursorIndexOfServiceId);
              _tmpService = _collectionService.get(_tmpKey_5);
              _item = new AppointmentWithDetails(_tmpAppointment,_tmpPet,_tmpOwner,_tmpService);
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
  public Flow<List<AppointmentWithDetails>> getByPetIdFlow(final long petId) {
    final String _sql = "SELECT * FROM appointments WHERE pet_id = ? ORDER BY date_time DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, petId);
    return CoroutinesRoom.createFlow(__db, true, new String[] {"pets", "owners", "services",
        "appointments"}, new Callable<List<AppointmentWithDetails>>() {
      @Override
      @NonNull
      public List<AppointmentWithDetails> call() throws Exception {
        __db.beginTransaction();
        try {
          final Cursor _cursor = DBUtil.query(__db, _statement, true, null);
          try {
            final int _cursorIndexOfAppointmentId = CursorUtil.getColumnIndexOrThrow(_cursor, "appointment_id");
            final int _cursorIndexOfPetId = CursorUtil.getColumnIndexOrThrow(_cursor, "pet_id");
            final int _cursorIndexOfOwnerId = CursorUtil.getColumnIndexOrThrow(_cursor, "owner_id");
            final int _cursorIndexOfServiceId = CursorUtil.getColumnIndexOrThrow(_cursor, "service_id");
            final int _cursorIndexOfDateTime = CursorUtil.getColumnIndexOrThrow(_cursor, "date_time");
            final int _cursorIndexOfEndDateTime = CursorUtil.getColumnIndexOrThrow(_cursor, "end_date_time");
            final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
            final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
            final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "created_at");
            final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updated_at");
            final LongSparseArray<PetEntity> _collectionPet = new LongSparseArray<PetEntity>();
            final LongSparseArray<OwnerEntity> _collectionOwner = new LongSparseArray<OwnerEntity>();
            final LongSparseArray<ServiceEntity> _collectionService = new LongSparseArray<ServiceEntity>();
            while (_cursor.moveToNext()) {
              final long _tmpKey;
              _tmpKey = _cursor.getLong(_cursorIndexOfPetId);
              _collectionPet.put(_tmpKey, null);
              final long _tmpKey_1;
              _tmpKey_1 = _cursor.getLong(_cursorIndexOfOwnerId);
              _collectionOwner.put(_tmpKey_1, null);
              final long _tmpKey_2;
              _tmpKey_2 = _cursor.getLong(_cursorIndexOfServiceId);
              _collectionService.put(_tmpKey_2, null);
            }
            _cursor.moveToPosition(-1);
            __fetchRelationshippetsAscomPetcareAppDataLocalEntityPetEntity(_collectionPet);
            __fetchRelationshipownersAscomPetcareAppDataLocalEntityOwnerEntity(_collectionOwner);
            __fetchRelationshipservicesAscomPetcareAppDataLocalEntityServiceEntity(_collectionService);
            final List<AppointmentWithDetails> _result = new ArrayList<AppointmentWithDetails>(_cursor.getCount());
            while (_cursor.moveToNext()) {
              final AppointmentWithDetails _item;
              final AppointmentEntity _tmpAppointment;
              final long _tmpAppointmentId;
              _tmpAppointmentId = _cursor.getLong(_cursorIndexOfAppointmentId);
              final long _tmpPetId;
              _tmpPetId = _cursor.getLong(_cursorIndexOfPetId);
              final long _tmpOwnerId;
              _tmpOwnerId = _cursor.getLong(_cursorIndexOfOwnerId);
              final long _tmpServiceId;
              _tmpServiceId = _cursor.getLong(_cursorIndexOfServiceId);
              final long _tmpDateTime;
              _tmpDateTime = _cursor.getLong(_cursorIndexOfDateTime);
              final long _tmpEndDateTime;
              _tmpEndDateTime = _cursor.getLong(_cursorIndexOfEndDateTime);
              final AppointmentStatus _tmpStatus;
              final String _tmp;
              _tmp = _cursor.getString(_cursorIndexOfStatus);
              _tmpStatus = __converters.toAppointmentStatus(_tmp);
              final String _tmpNotes;
              if (_cursor.isNull(_cursorIndexOfNotes)) {
                _tmpNotes = null;
              } else {
                _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
              }
              final long _tmpCreatedAt;
              _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
              final long _tmpUpdatedAt;
              _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
              _tmpAppointment = new AppointmentEntity(_tmpAppointmentId,_tmpPetId,_tmpOwnerId,_tmpServiceId,_tmpDateTime,_tmpEndDateTime,_tmpStatus,_tmpNotes,_tmpCreatedAt,_tmpUpdatedAt);
              final PetEntity _tmpPet;
              final long _tmpKey_3;
              _tmpKey_3 = _cursor.getLong(_cursorIndexOfPetId);
              _tmpPet = _collectionPet.get(_tmpKey_3);
              final OwnerEntity _tmpOwner;
              final long _tmpKey_4;
              _tmpKey_4 = _cursor.getLong(_cursorIndexOfOwnerId);
              _tmpOwner = _collectionOwner.get(_tmpKey_4);
              final ServiceEntity _tmpService;
              final long _tmpKey_5;
              _tmpKey_5 = _cursor.getLong(_cursorIndexOfServiceId);
              _tmpService = _collectionService.get(_tmpKey_5);
              _item = new AppointmentWithDetails(_tmpAppointment,_tmpPet,_tmpOwner,_tmpService);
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
  public Object countConflicting(final long proposedStart, final long proposedEnd,
      final long excludeId, final Continuation<? super Integer> $completion) {
    final String _sql = "\n"
            + "        SELECT COUNT(*) FROM appointments\n"
            + "        WHERE date_time < ?\n"
            + "          AND end_date_time > ?\n"
            + "          AND status NOT IN ('CANCELLED', 'NO_SHOW')\n"
            + "          AND appointment_id != ?\n"
            + "    ";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 3);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, proposedEnd);
    _argIndex = 2;
    _statement.bindLong(_argIndex, proposedStart);
    _argIndex = 3;
    _statement.bindLong(_argIndex, excludeId);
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
  public Flow<Integer> getTodayCountFlow(final long dayStart, final long dayEnd) {
    final String _sql = "\n"
            + "        SELECT COUNT(*) FROM appointments\n"
            + "        WHERE date_time >= ? AND date_time < ?\n"
            + "          AND status NOT IN ('CANCELLED', 'NO_SHOW')\n"
            + "    ";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, dayStart);
    _argIndex = 2;
    _statement.bindLong(_argIndex, dayEnd);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"appointments"}, new Callable<Integer>() {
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

  @Override
  public Flow<Integer> getUpcomingCountFlow(final long now) {
    final String _sql = "SELECT COUNT(*) FROM appointments WHERE status IN ('SCHEDULED', 'CONFIRMED') AND date_time >= ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, now);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"appointments"}, new Callable<Integer>() {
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
      @NonNull final LongSparseArray<PetEntity> _map) {
    if (_map.isEmpty()) {
      return;
    }
    if (_map.size() > RoomDatabase.MAX_BIND_PARAMETER_CNT) {
      RelationUtil.recursiveFetchLongSparseArray(_map, false, (map) -> {
        __fetchRelationshippetsAscomPetcareAppDataLocalEntityPetEntity(map);
        return Unit.INSTANCE;
      });
      return;
    }
    final StringBuilder _stringBuilder = StringUtil.newStringBuilder();
    _stringBuilder.append("SELECT `pet_id`,`owner_id`,`name`,`species`,`breed`,`date_of_birth`,`weight`,`sex`,`notes`,`created_at` FROM `pets` WHERE `pet_id` IN (");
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
      final int _itemKeyIndex = CursorUtil.getColumnIndex(_cursor, "pet_id");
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
        if (_map.containsKey(_tmpKey)) {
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
          _map.put(_tmpKey, _item_1);
        }
      }
    } finally {
      _cursor.close();
    }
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

  private void __fetchRelationshipservicesAscomPetcareAppDataLocalEntityServiceEntity(
      @NonNull final LongSparseArray<ServiceEntity> _map) {
    if (_map.isEmpty()) {
      return;
    }
    if (_map.size() > RoomDatabase.MAX_BIND_PARAMETER_CNT) {
      RelationUtil.recursiveFetchLongSparseArray(_map, false, (map) -> {
        __fetchRelationshipservicesAscomPetcareAppDataLocalEntityServiceEntity(map);
        return Unit.INSTANCE;
      });
      return;
    }
    final StringBuilder _stringBuilder = StringUtil.newStringBuilder();
    _stringBuilder.append("SELECT `service_id`,`name`,`description`,`duration_minutes`,`price`,`category`,`is_active` FROM `services` WHERE `service_id` IN (");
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
      final int _itemKeyIndex = CursorUtil.getColumnIndex(_cursor, "service_id");
      if (_itemKeyIndex == -1) {
        return;
      }
      final int _cursorIndexOfServiceId = 0;
      final int _cursorIndexOfName = 1;
      final int _cursorIndexOfDescription = 2;
      final int _cursorIndexOfDurationMinutes = 3;
      final int _cursorIndexOfPrice = 4;
      final int _cursorIndexOfCategory = 5;
      final int _cursorIndexOfIsActive = 6;
      while (_cursor.moveToNext()) {
        final long _tmpKey;
        _tmpKey = _cursor.getLong(_itemKeyIndex);
        if (_map.containsKey(_tmpKey)) {
          final ServiceEntity _item_1;
          final long _tmpServiceId;
          _tmpServiceId = _cursor.getLong(_cursorIndexOfServiceId);
          final String _tmpName;
          _tmpName = _cursor.getString(_cursorIndexOfName);
          final String _tmpDescription;
          if (_cursor.isNull(_cursorIndexOfDescription)) {
            _tmpDescription = null;
          } else {
            _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
          }
          final int _tmpDurationMinutes;
          _tmpDurationMinutes = _cursor.getInt(_cursorIndexOfDurationMinutes);
          final double _tmpPrice;
          _tmpPrice = _cursor.getDouble(_cursorIndexOfPrice);
          final ServiceCategory _tmpCategory;
          final String _tmp;
          _tmp = _cursor.getString(_cursorIndexOfCategory);
          _tmpCategory = __converters.toServiceCategory(_tmp);
          final boolean _tmpIsActive;
          final int _tmp_1;
          _tmp_1 = _cursor.getInt(_cursorIndexOfIsActive);
          _tmpIsActive = _tmp_1 != 0;
          _item_1 = new ServiceEntity(_tmpServiceId,_tmpName,_tmpDescription,_tmpDurationMinutes,_tmpPrice,_tmpCategory,_tmpIsActive);
          _map.put(_tmpKey, _item_1);
        }
      }
    } finally {
      _cursor.close();
    }
  }
}
