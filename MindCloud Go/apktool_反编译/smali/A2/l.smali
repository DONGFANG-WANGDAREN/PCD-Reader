.class public LA2/l;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ld3/b;
.implements Lh3/n;
.implements Lh3/s;
.implements Lh3/r;
.implements Le3/a;


# instance fields
.field public final A:Ljava/util/concurrent/ConcurrentHashMap;

.field public final B:Ljava/util/concurrent/ConcurrentHashMap;

.field public C:Ljava/util/HashMap;

.field public final D:Ljava/util/HashMap;

.field public E:I

.field public final F:LA2/g;

.field public final G:LA2/g;

.field public final H:LA2/g;

.field public I:LA2/h;

.field public final J:LA2/i;

.field public K:I

.field public k:Landroid/app/Application;

.field public l:Lh3/p;

.field public m:Landroid/bluetooth/BluetoothManager;

.field public n:Landroid/bluetooth/BluetoothAdapter;

.field public o:Z

.field public p:Ld3/a;

.field public q:Le3/b;

.field public final r:Ljava/util/concurrent/Semaphore;

.field public final s:Ljava/util/concurrent/ConcurrentHashMap;

.field public final t:Ljava/util/concurrent/ConcurrentHashMap;

.field public final u:Ljava/util/concurrent/ConcurrentHashMap;

.field public final v:Ljava/util/concurrent/ConcurrentHashMap;

.field public final w:Ljava/util/concurrent/ConcurrentHashMap;

.field public final x:Ljava/util/concurrent/ConcurrentHashMap;

.field public final y:Ljava/util/concurrent/ConcurrentHashMap;

.field public final z:Ljava/util/concurrent/ConcurrentHashMap;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x5

    .line 5
    iput v0, p0, LA2/l;->K:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, LA2/l;->o:Z

    .line 9
    .line 10
    new-instance v0, Ljava/util/concurrent/Semaphore;

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    invoke-direct {v0, v1}, Ljava/util/concurrent/Semaphore;-><init>(I)V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, LA2/l;->r:Ljava/util/concurrent/Semaphore;

    .line 17
    .line 18
    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    .line 19
    .line 20
    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, LA2/l;->s:Ljava/util/concurrent/ConcurrentHashMap;

    .line 24
    .line 25
    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    .line 26
    .line 27
    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 28
    .line 29
    .line 30
    iput-object v0, p0, LA2/l;->t:Ljava/util/concurrent/ConcurrentHashMap;

    .line 31
    .line 32
    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    .line 33
    .line 34
    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 35
    .line 36
    .line 37
    iput-object v0, p0, LA2/l;->u:Ljava/util/concurrent/ConcurrentHashMap;

    .line 38
    .line 39
    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    .line 40
    .line 41
    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 42
    .line 43
    .line 44
    iput-object v0, p0, LA2/l;->v:Ljava/util/concurrent/ConcurrentHashMap;

    .line 45
    .line 46
    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    .line 47
    .line 48
    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 49
    .line 50
    .line 51
    iput-object v0, p0, LA2/l;->w:Ljava/util/concurrent/ConcurrentHashMap;

    .line 52
    .line 53
    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    .line 54
    .line 55
    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 56
    .line 57
    .line 58
    iput-object v0, p0, LA2/l;->x:Ljava/util/concurrent/ConcurrentHashMap;

    .line 59
    .line 60
    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    .line 61
    .line 62
    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 63
    .line 64
    .line 65
    iput-object v0, p0, LA2/l;->y:Ljava/util/concurrent/ConcurrentHashMap;

    .line 66
    .line 67
    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    .line 68
    .line 69
    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 70
    .line 71
    .line 72
    iput-object v0, p0, LA2/l;->z:Ljava/util/concurrent/ConcurrentHashMap;

    .line 73
    .line 74
    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    .line 75
    .line 76
    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 77
    .line 78
    .line 79
    iput-object v0, p0, LA2/l;->A:Ljava/util/concurrent/ConcurrentHashMap;

    .line 80
    .line 81
    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    .line 82
    .line 83
    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 84
    .line 85
    .line 86
    iput-object v0, p0, LA2/l;->B:Ljava/util/concurrent/ConcurrentHashMap;

    .line 87
    .line 88
    new-instance v0, Ljava/util/HashMap;

    .line 89
    .line 90
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 91
    .line 92
    .line 93
    iput-object v0, p0, LA2/l;->C:Ljava/util/HashMap;

    .line 94
    .line 95
    new-instance v0, Ljava/util/HashMap;

    .line 96
    .line 97
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 98
    .line 99
    .line 100
    iput-object v0, p0, LA2/l;->D:Ljava/util/HashMap;

    .line 101
    .line 102
    const/16 v0, 0x5ac

    .line 103
    .line 104
    iput v0, p0, LA2/l;->E:I

    .line 105
    .line 106
    new-instance v0, LA2/g;

    .line 107
    .line 108
    const/4 v1, 0x0

    .line 109
    invoke-direct {v0, p0, v1}, LA2/g;-><init>(LA2/l;I)V

    .line 110
    .line 111
    .line 112
    iput-object v0, p0, LA2/l;->F:LA2/g;

    .line 113
    .line 114
    new-instance v0, LA2/g;

    .line 115
    .line 116
    const/4 v1, 0x1

    .line 117
    invoke-direct {v0, p0, v1}, LA2/g;-><init>(LA2/l;I)V

    .line 118
    .line 119
    .line 120
    iput-object v0, p0, LA2/l;->G:LA2/g;

    .line 121
    .line 122
    new-instance v0, LA2/g;

    .line 123
    .line 124
    const/4 v1, 0x2

    .line 125
    invoke-direct {v0, p0, v1}, LA2/g;-><init>(LA2/l;I)V

    .line 126
    .line 127
    .line 128
    iput-object v0, p0, LA2/l;->H:LA2/g;

    .line 129
    .line 130
    new-instance v0, LA2/i;

    .line 131
    .line 132
    invoke-direct {v0, p0}, LA2/i;-><init>(LA2/l;)V

    .line 133
    .line 134
    .line 135
    iput-object v0, p0, LA2/l;->J:LA2/i;

    .line 136
    .line 137
    return-void
.end method

.method public static c([B)Ljava/lang/String;
    .locals 6

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    const-string p0, ""

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 7
    .line 8
    array-length v1, p0

    .line 9
    mul-int/lit8 v1, v1, 0x2

    .line 10
    .line 11
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 12
    .line 13
    .line 14
    array-length v1, p0

    .line 15
    const/4 v2, 0x0

    .line 16
    :goto_0
    if-ge v2, v1, :cond_1

    .line 17
    .line 18
    aget-byte v3, p0, v2

    .line 19
    .line 20
    shr-int/lit8 v4, v3, 0x4

    .line 21
    .line 22
    and-int/lit8 v4, v4, 0xf

    .line 23
    .line 24
    const/16 v5, 0x10

    .line 25
    .line 26
    invoke-static {v4, v5}, Ljava/lang/Character;->forDigit(II)C

    .line 27
    .line 28
    .line 29
    move-result v4

    .line 30
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    and-int/lit8 v3, v3, 0xf

    .line 34
    .line 35
    invoke-static {v3, v5}, Ljava/lang/Character;->forDigit(II)C

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    add-int/lit8 v2, v2, 0x1

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_1
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    return-object p0
.end method

.method public static d(I)Ljava/lang/String;
    .locals 2

    .line 1
    const/16 v0, 0x101

    .line 2
    .line 3
    if-eq p0, v0, :cond_0

    .line 4
    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    packed-switch p0, :pswitch_data_1

    .line 9
    .line 10
    .line 11
    const-string v0, "UNKNOWN_GATT_ERROR ("

    .line 12
    .line 13
    const-string v1, ")"

    .line 14
    .line 15
    invoke-static {v0, p0, v1}, LA2/j;->j(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0

    .line 20
    :pswitch_0
    const-string p0, "GATT_CONNECTION_CONGESTED"

    .line 21
    .line 22
    return-object p0

    .line 23
    :pswitch_1
    const-string p0, "GATT_NOT_ENCRYPTED"

    .line 24
    .line 25
    return-object p0

    .line 26
    :pswitch_2
    const-string p0, "GATT_ENCRYPTED_NO_MITM"

    .line 27
    .line 28
    return-object p0

    .line 29
    :pswitch_3
    const-string p0, "GATT_SERVICE_STARTED"

    .line 30
    .line 31
    return-object p0

    .line 32
    :pswitch_4
    const-string p0, "GATT_INVALID_CFG"

    .line 33
    .line 34
    return-object p0

    .line 35
    :pswitch_5
    const-string p0, "GATT_MORE"

    .line 36
    .line 37
    return-object p0

    .line 38
    :pswitch_6
    const-string p0, "GATT_AUTH_FAIL"

    .line 39
    .line 40
    return-object p0

    .line 41
    :pswitch_7
    const-string p0, "GATT_PENDING"

    .line 42
    .line 43
    return-object p0

    .line 44
    :pswitch_8
    const-string p0, "GATT_ILLEGAL_PARAMETER"

    .line 45
    .line 46
    return-object p0

    .line 47
    :pswitch_9
    const-string p0, "GATT_CMD_STARTED"

    .line 48
    .line 49
    return-object p0

    .line 50
    :pswitch_a
    const-string p0, "GATT_ERROR"

    .line 51
    .line 52
    return-object p0

    .line 53
    :pswitch_b
    const-string p0, "GATT_BUSY"

    .line 54
    .line 55
    return-object p0

    .line 56
    :pswitch_c
    const-string p0, "GATT_DB_FULL"

    .line 57
    .line 58
    return-object p0

    .line 59
    :pswitch_d
    const-string p0, "GATT_WRONG_STATE"

    .line 60
    .line 61
    return-object p0

    .line 62
    :pswitch_e
    const-string p0, "GATT_INTERNAL_ERROR"

    .line 63
    .line 64
    return-object p0

    .line 65
    :pswitch_f
    const-string p0, "GATT_NO_RESOURCES"

    .line 66
    .line 67
    return-object p0

    .line 68
    :pswitch_10
    const-string p0, "GATT_INSUFFICIENT_RESOURCES"

    .line 69
    .line 70
    return-object p0

    .line 71
    :pswitch_11
    const-string p0, "GATT_UNSUPPORTED_GROUP"

    .line 72
    .line 73
    return-object p0

    .line 74
    :pswitch_12
    const-string p0, "GATT_INSUFFICIENT_ENCRYPTION"

    .line 75
    .line 76
    return-object p0

    .line 77
    :pswitch_13
    const-string p0, "GATT_UNLIKELY"

    .line 78
    .line 79
    return-object p0

    .line 80
    :pswitch_14
    const-string p0, "GATT_INVALID_ATTRIBUTE_LENGTH"

    .line 81
    .line 82
    return-object p0

    .line 83
    :pswitch_15
    const-string p0, "GATT_INSUFFICIENT_KEY_SIZE"

    .line 84
    .line 85
    return-object p0

    .line 86
    :pswitch_16
    const-string p0, "GATT_ATTR_NOT_LONG"

    .line 87
    .line 88
    return-object p0

    .line 89
    :pswitch_17
    const-string p0, "GATT_ATTR_NOT_FOUND"

    .line 90
    .line 91
    return-object p0

    .line 92
    :pswitch_18
    const-string p0, "GATT_PREPARE_QUEUE_FULL"

    .line 93
    .line 94
    return-object p0

    .line 95
    :pswitch_19
    const-string p0, "GATT_INSUFFICIENT_AUTHORIZATION"

    .line 96
    .line 97
    return-object p0

    .line 98
    :pswitch_1a
    const-string p0, "GATT_INVALID_OFFSET"

    .line 99
    .line 100
    return-object p0

    .line 101
    :pswitch_1b
    const-string p0, "GATT_REQUEST_NOT_SUPPORTED"

    .line 102
    .line 103
    return-object p0

    .line 104
    :pswitch_1c
    const-string p0, "GATT_INSUFFICIENT_AUTHENTICATION"

    .line 105
    .line 106
    return-object p0

    .line 107
    :pswitch_1d
    const-string p0, "GATT_INVALID_PDU"

    .line 108
    .line 109
    return-object p0

    .line 110
    :pswitch_1e
    const-string p0, "GATT_WRITE_NOT_PERMITTED"

    .line 111
    .line 112
    return-object p0

    .line 113
    :pswitch_1f
    const-string p0, "GATT_READ_NOT_PERMITTED"

    .line 114
    .line 115
    return-object p0

    .line 116
    :pswitch_20
    const-string p0, "GATT_INVALID_HANDLE"

    .line 117
    .line 118
    return-object p0

    .line 119
    :pswitch_21
    const-string p0, "GATT_SUCCESS"

    .line 120
    .line 121
    return-object p0

    .line 122
    :cond_0
    const-string p0, "GATT_FAILURE"

    .line 123
    .line 124
    return-object p0

    .line 125
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_21
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
    .end packed-switch

    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    :pswitch_data_1
    .packed-switch 0x80
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static e(I)Ljava/lang/String;
    .locals 2

    .line 1
    const/16 v0, 0x85

    .line 2
    .line 3
    if-eq p0, v0, :cond_3

    .line 4
    .line 5
    const/16 v0, 0x8f

    .line 6
    .line 7
    if-eq p0, v0, :cond_2

    .line 8
    .line 9
    const/16 v0, 0x93

    .line 10
    .line 11
    if-eq p0, v0, :cond_1

    .line 12
    .line 13
    const/16 v0, 0x101

    .line 14
    .line 15
    if-eq p0, v0, :cond_0

    .line 16
    .line 17
    packed-switch p0, :pswitch_data_0

    .line 18
    .line 19
    .line 20
    const-string v0, "UNKNOWN_HCI_ERROR ("

    .line 21
    .line 22
    const-string v1, ")"

    .line 23
    .line 24
    invoke-static {v0, p0, v1}, LA2/j;->j(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    return-object p0

    .line 29
    :pswitch_0
    const-string p0, "PACKET_TOO_LONG"

    .line 30
    .line 31
    return-object p0

    .line 32
    :pswitch_1
    const-string p0, "OPERATION_CANCELLED_BY_HOST"

    .line 33
    .line 34
    return-object p0

    .line 35
    :pswitch_2
    const-string p0, "LIMIT_REACHED"

    .line 36
    .line 37
    return-object p0

    .line 38
    :pswitch_3
    const-string p0, "UNKNOWN_ADVERTISING_IDENTIFIER"

    .line 39
    .line 40
    return-object p0

    .line 41
    :pswitch_4
    const-string p0, "TYPE0_SUBMAP_NOT_DEFINED"

    .line 42
    .line 43
    return-object p0

    .line 44
    :pswitch_5
    const-string p0, "COARSE_CLOCK_ADJUSTMENT_REJECTED"

    .line 45
    .line 46
    return-object p0

    .line 47
    :pswitch_6
    const-string p0, "MAC_CONNECTION_FAILED"

    .line 48
    .line 49
    return-object p0

    .line 50
    :pswitch_7
    const-string p0, "CONNECTION_FAILED_ESTABLISHMENT"

    .line 51
    .line 52
    return-object p0

    .line 53
    :pswitch_8
    const-string p0, "CONNECTION_TERMINATED_MIC_FAILURE"

    .line 54
    .line 55
    return-object p0

    .line 56
    :pswitch_9
    const-string p0, "ADVERTISING_TIMEOUT"

    .line 57
    .line 58
    return-object p0

    .line 59
    :pswitch_a
    const-string p0, "UNACCEPTABLE_CONNECTION_PARAMETERS"

    .line 60
    .line 61
    return-object p0

    .line 62
    :pswitch_b
    const-string p0, "CONTROLLER_BUSY"

    .line 63
    .line 64
    return-object p0

    .line 65
    :pswitch_c
    const-string p0, "CONNECTION_REJECTED_NO_SUITABLE_CHANNEL"

    .line 66
    .line 67
    return-object p0

    .line 68
    :pswitch_d
    const-string p0, "HOST_BUSY_PAIRING"

    .line 69
    .line 70
    return-object p0

    .line 71
    :pswitch_e
    const-string p0, "SECURE_SIMPLE_PAIRING_NOT_SUPPORTED"

    .line 72
    .line 73
    return-object p0

    .line 74
    :pswitch_f
    const-string p0, "INQUIRY_RESPONSE_TOO_LARGE"

    .line 75
    .line 76
    return-object p0

    .line 77
    :pswitch_10
    const-string p0, "ROLE_SWITCH_FAILED"

    .line 78
    .line 79
    return-object p0

    .line 80
    :pswitch_11
    const-string p0, "RESERVED_SLOT_VIOLATION"

    .line 81
    .line 82
    return-object p0

    .line 83
    :pswitch_12
    const-string p0, "UNDEFINED_0x33"

    .line 84
    .line 85
    return-object p0

    .line 86
    :pswitch_13
    const-string p0, "ROLE_SWITCH_PENDING"

    .line 87
    .line 88
    return-object p0

    .line 89
    :pswitch_14
    const-string p0, "UNDEFINED_0x31"

    .line 90
    .line 91
    return-object p0

    .line 92
    :pswitch_15
    const-string p0, "PARAMETER_OUT_OF_RANGE"

    .line 93
    .line 94
    return-object p0

    .line 95
    :pswitch_16
    const-string p0, "INSUFFICIENT_SECURITY"

    .line 96
    .line 97
    return-object p0

    .line 98
    :pswitch_17
    const-string p0, "CHANNEL_CLASSIFICATION_NOT_SUPPORTED"

    .line 99
    .line 100
    return-object p0

    .line 101
    :pswitch_18
    const-string p0, "QOS_REJECTED"

    .line 102
    .line 103
    return-object p0

    .line 104
    :pswitch_19
    const-string p0, "QOS_UNACCEPTABLE_PARAMETER"

    .line 105
    .line 106
    return-object p0

    .line 107
    :pswitch_1a
    const-string p0, "UNDEFINED_0x2B"

    .line 108
    .line 109
    return-object p0

    .line 110
    :pswitch_1b
    const-string p0, "DIFFERENT_TRANSACTION_COLLISION"

    .line 111
    .line 112
    return-object p0

    .line 113
    :pswitch_1c
    const-string p0, "PAIRING_WITH_UNIT_KEY_NOT_SUPPORTED"

    .line 114
    .line 115
    return-object p0

    .line 116
    :pswitch_1d
    const-string p0, "INSTANT_PASSED"

    .line 117
    .line 118
    return-object p0

    .line 119
    :pswitch_1e
    const-string p0, "REQUESTED_QOS_NOT_SUPPORTED"

    .line 120
    .line 121
    return-object p0

    .line 122
    :pswitch_1f
    const-string p0, "LINK_KEY_CANNOT_BE_EXCHANGED"

    .line 123
    .line 124
    return-object p0

    .line 125
    :pswitch_20
    const-string p0, "ENCRYPTION_MODE_NOT_ACCEPTABLE"

    .line 126
    .line 127
    return-object p0

    .line 128
    :pswitch_21
    const-string p0, "LMP_PDU_NOT_ALLOWED"

    .line 129
    .line 130
    return-object p0

    .line 131
    :pswitch_22
    const-string p0, "LMP_OR_LL_ERROR_TRANS_COLLISION"

    .line 132
    .line 133
    return-object p0

    .line 134
    :pswitch_23
    const-string p0, "LMP_OR_LL_RESPONSE_TIMEOUT"

    .line 135
    .line 136
    return-object p0

    .line 137
    :pswitch_24
    const-string p0, "ROLE_CHANGE_NOT_ALLOWED"

    .line 138
    .line 139
    return-object p0

    .line 140
    :pswitch_25
    const-string p0, "UNSUPPORTED_LMP_OR_LL_PARAMETER_VALUE"

    .line 141
    .line 142
    return-object p0

    .line 143
    :pswitch_26
    const-string p0, "UNSPECIFIED"

    .line 144
    .line 145
    return-object p0

    .line 146
    :pswitch_27
    const-string p0, "INVALID_LMP_OR_LL_PARAMETERS"

    .line 147
    .line 148
    return-object p0

    .line 149
    :pswitch_28
    const-string p0, "SCO_AIR_MODE_REJECTED"

    .line 150
    .line 151
    return-object p0

    .line 152
    :pswitch_29
    const-string p0, "SCO_INTERVAL_REJECTED"

    .line 153
    .line 154
    return-object p0

    .line 155
    :pswitch_2a
    const-string p0, "SCO_OFFSET_REJECTED"

    .line 156
    .line 157
    return-object p0

    .line 158
    :pswitch_2b
    const-string p0, "UNSUPPORTED_REMOTE_FEATURE"

    .line 159
    .line 160
    return-object p0

    .line 161
    :pswitch_2c
    const-string p0, "UNKNOWN_LMP_PDU"

    .line 162
    .line 163
    return-object p0

    .line 164
    :pswitch_2d
    const-string p0, "PAIRING_NOT_ALLOWED"

    .line 165
    .line 166
    return-object p0

    .line 167
    :pswitch_2e
    const-string p0, "REPEATED_ATTEMPTS"

    .line 168
    .line 169
    return-object p0

    .line 170
    :pswitch_2f
    const-string p0, "CONNECTION_TERMINATED_BY_LOCAL_HOST"

    .line 171
    .line 172
    return-object p0

    .line 173
    :pswitch_30
    const-string p0, "REMOTE_DEVICE_TERMINATED_CONNECTION_POWER_OFF"

    .line 174
    .line 175
    return-object p0

    .line 176
    :pswitch_31
    const-string p0, "REMOTE_DEVICE_TERMINATED_CONNECTION_LOW_RESOURCES"

    .line 177
    .line 178
    return-object p0

    .line 179
    :pswitch_32
    const-string p0, "REMOTE_USER_TERMINATED_CONNECTION"

    .line 180
    .line 181
    return-object p0

    .line 182
    :pswitch_33
    const-string p0, "INVALID_COMMAND_PARAMETERS"

    .line 183
    .line 184
    return-object p0

    .line 185
    :pswitch_34
    const-string p0, "UNSUPPORTED_PARAMETER_VALUE"

    .line 186
    .line 187
    return-object p0

    .line 188
    :pswitch_35
    const-string p0, "CONNECTION_ACCEPT_TIMEOUT_EXCEEDED"

    .line 189
    .line 190
    return-object p0

    .line 191
    :pswitch_36
    const-string p0, "CONNECTION_REJECTED_UNACCEPTABLE_MAC_ADDRESS"

    .line 192
    .line 193
    return-object p0

    .line 194
    :pswitch_37
    const-string p0, "CONNECTION_REJECTED_SECURITY_REASONS"

    .line 195
    .line 196
    return-object p0

    .line 197
    :pswitch_38
    const-string p0, "CONNECTION_REJECTED_LIMITED_RESOURCES"

    .line 198
    .line 199
    return-object p0

    .line 200
    :pswitch_39
    const-string p0, "COMMAND_DISALLOWED"

    .line 201
    .line 202
    return-object p0

    .line 203
    :pswitch_3a
    const-string p0, "CONNECTION_ALREADY_EXISTS"

    .line 204
    .line 205
    return-object p0

    .line 206
    :pswitch_3b
    const-string p0, "MAX_NUM_OF_CONNECTIONS_EXCEEDED"

    .line 207
    .line 208
    return-object p0

    .line 209
    :pswitch_3c
    const-string p0, "CONNECTION_LIMIT_EXCEEDED"

    .line 210
    .line 211
    return-object p0

    .line 212
    :pswitch_3d
    const-string p0, "LINK_SUPERVISION_TIMEOUT"

    .line 213
    .line 214
    return-object p0

    .line 215
    :pswitch_3e
    const-string p0, "MEMORY_FULL"

    .line 216
    .line 217
    return-object p0

    .line 218
    :pswitch_3f
    const-string p0, "PIN_OR_KEY_MISSING"

    .line 219
    .line 220
    return-object p0

    .line 221
    :pswitch_40
    const-string p0, "AUTHENTICATION_FAILURE"

    .line 222
    .line 223
    return-object p0

    .line 224
    :pswitch_41
    const-string p0, "PAGE_TIMEOUT"

    .line 225
    .line 226
    return-object p0

    .line 227
    :pswitch_42
    const-string p0, "HARDWARE_FAILURE"

    .line 228
    .line 229
    return-object p0

    .line 230
    :pswitch_43
    const-string p0, "UNKNOWN_CONNECTION_IDENTIFIER"

    .line 231
    .line 232
    return-object p0

    .line 233
    :pswitch_44
    const-string p0, "UNKNOWN_COMMAND"

    .line 234
    .line 235
    return-object p0

    .line 236
    :pswitch_45
    const-string p0, "SUCCESS"

    .line 237
    .line 238
    return-object p0

    .line 239
    :cond_0
    const-string p0, "FAILURE_REGISTERING_CLIENT"

    .line 240
    .line 241
    return-object p0

    .line 242
    :cond_1
    const-string p0, "GATT_CONNECTION_TIMEOUT"

    .line 243
    .line 244
    return-object p0

    .line 245
    :cond_2
    const-string p0, "GATT_CONNECTION_CONGESTED"

    .line 246
    .line 247
    return-object p0

    .line 248
    :cond_3
    const-string p0, "ANDROID_SPECIFIC_ERROR"

    .line 249
    .line 250
    return-object p0

    .line 251
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_45
        :pswitch_44
        :pswitch_43
        :pswitch_42
        :pswitch_41
        :pswitch_40
        :pswitch_3f
        :pswitch_3e
        :pswitch_3d
        :pswitch_3c
        :pswitch_3b
        :pswitch_3a
        :pswitch_39
        :pswitch_38
        :pswitch_37
        :pswitch_36
        :pswitch_35
        :pswitch_34
        :pswitch_33
        :pswitch_32
        :pswitch_31
        :pswitch_30
        :pswitch_2f
        :pswitch_2e
        :pswitch_2d
        :pswitch_2c
        :pswitch_2b
        :pswitch_2a
        :pswitch_29
        :pswitch_28
        :pswitch_27
        :pswitch_26
        :pswitch_25
        :pswitch_24
        :pswitch_23
        :pswitch_22
        :pswitch_21
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static f(I)Ljava/lang/String;
    .locals 2

    .line 1
    packed-switch p0, :pswitch_data_0

    .line 2
    .line 3
    .line 4
    const-string v0, "UNKNOWN_SCAN_ERROR ("

    .line 5
    .line 6
    const-string v1, ")"

    .line 7
    .line 8
    invoke-static {v0, p0, v1}, LA2/j;->j(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0

    .line 13
    :pswitch_0
    const-string p0, "SCAN_FAILED_SCANNING_TOO_FREQUENTLY"

    .line 14
    .line 15
    return-object p0

    .line 16
    :pswitch_1
    const-string p0, "SCAN_FAILED_OUT_OF_HARDWARE_RESOURCES"

    .line 17
    .line 18
    return-object p0

    .line 19
    :pswitch_2
    const-string p0, "SCAN_FAILED_FEATURE_UNSUPPORTED"

    .line 20
    .line 21
    return-object p0

    .line 22
    :pswitch_3
    const-string p0, "SCAN_FAILED_INTERNAL_ERROR"

    .line 23
    .line 24
    return-object p0

    .line 25
    :pswitch_4
    const-string p0, "SCAN_FAILED_APPLICATION_REGISTRATION_FAILED"

    .line 26
    .line 27
    return-object p0

    .line 28
    :pswitch_5
    const-string p0, "SCAN_FAILED_ALREADY_STARTED"

    .line 29
    .line 30
    return-object p0

    .line 31
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static g(I)Ljava/lang/String;
    .locals 2

    .line 1
    if-eqz p0, :cond_7

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    if-eq p0, v0, :cond_6

    .line 5
    .line 6
    const/4 v0, 0x2

    .line 7
    if-eq p0, v0, :cond_5

    .line 8
    .line 9
    const/4 v0, 0x3

    .line 10
    if-eq p0, v0, :cond_4

    .line 11
    .line 12
    const/4 v0, 0x6

    .line 13
    if-eq p0, v0, :cond_3

    .line 14
    .line 15
    const v0, 0x7fffffff

    .line 16
    .line 17
    .line 18
    if-eq p0, v0, :cond_2

    .line 19
    .line 20
    const/16 v0, 0xc8

    .line 21
    .line 22
    if-eq p0, v0, :cond_1

    .line 23
    .line 24
    const/16 v0, 0xc9

    .line 25
    .line 26
    if-eq p0, v0, :cond_0

    .line 27
    .line 28
    packed-switch p0, :pswitch_data_0

    .line 29
    .line 30
    .line 31
    const-string v0, "UNKNOWN_BLE_ERROR ("

    .line 32
    .line 33
    const-string v1, ")"

    .line 34
    .line 35
    invoke-static {v0, p0, v1}, LA2/j;->j(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    return-object p0

    .line 40
    :pswitch_0
    const-string p0, "FEATURE_NOT_SUPPORTED"

    .line 41
    .line 42
    return-object p0

    .line 43
    :pswitch_1
    const-string p0, "FEATURE_SUPPORTED"

    .line 44
    .line 45
    return-object p0

    .line 46
    :pswitch_2
    const-string p0, "ERROR_PROFILE_SERVICE_NOT_BOUND"

    .line 47
    .line 48
    return-object p0

    .line 49
    :cond_0
    const-string p0, "ERROR_GATT_WRITE_REQUEST_BUSY"

    .line 50
    .line 51
    return-object p0

    .line 52
    :cond_1
    const-string p0, "ERROR_GATT_WRITE_NOT_ALLOWED"

    .line 53
    .line 54
    return-object p0

    .line 55
    :cond_2
    const-string p0, "ERROR_UNKNOWN"

    .line 56
    .line 57
    return-object p0

    .line 58
    :cond_3
    const-string p0, "ERROR_MISSING_BLUETOOTH_CONNECT_PERMISSION"

    .line 59
    .line 60
    return-object p0

    .line 61
    :cond_4
    const-string p0, "ERROR_DEVICE_NOT_BONDED"

    .line 62
    .line 63
    return-object p0

    .line 64
    :cond_5
    const-string p0, "ERROR_BLUETOOTH_NOT_ALLOWED"

    .line 65
    .line 66
    return-object p0

    .line 67
    :cond_6
    const-string p0, "ERROR_BLUETOOTH_NOT_ENABLED"

    .line 68
    .line 69
    return-object p0

    .line 70
    :cond_7
    const-string p0, "SUCCESS"

    .line 71
    .line 72
    return-object p0

    .line 73
    :pswitch_data_0
    .packed-switch 0x9
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static h(Landroid/bluetooth/BluetoothDevice;)Ljava/util/HashMap;
    .locals 3

    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "remote_id"

    .line 7
    .line 8
    invoke-virtual {p0}, Landroid/bluetooth/BluetoothDevice;->getAddress()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    const-string v1, "platform_name"

    .line 16
    .line 17
    invoke-virtual {p0}, Landroid/bluetooth/BluetoothDevice;->getName()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    invoke-virtual {v0, v1, p0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    return-object v0
.end method

.method public static i(Landroid/bluetooth/BluetoothDevice;Landroid/bluetooth/BluetoothGattService;Landroid/bluetooth/BluetoothGattService;Landroid/bluetooth/BluetoothGatt;)Ljava/util/HashMap;
    .locals 15

    .line 1
    move-object/from16 v0, p3

    .line 2
    .line 3
    new-instance v1, Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-virtual/range {p1 .. p1}, Landroid/bluetooth/BluetoothGattService;->getCharacteristics()Ljava/util/List;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    const-string v4, "remote_id"

    .line 21
    .line 22
    const-string v5, "primary_service_uuid"

    .line 23
    .line 24
    const-string v6, "service_uuid"

    .line 25
    .line 26
    if-eqz v3, :cond_d

    .line 27
    .line 28
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    check-cast v3, Landroid/bluetooth/BluetoothGattCharacteristic;

    .line 33
    .line 34
    new-instance v7, Ljava/util/ArrayList;

    .line 35
    .line 36
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v3}, Landroid/bluetooth/BluetoothGattCharacteristic;->getDescriptors()Ljava/util/List;

    .line 40
    .line 41
    .line 42
    move-result-object v8

    .line 43
    invoke-interface {v8}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 44
    .line 45
    .line 46
    move-result-object v8

    .line 47
    :goto_1
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    .line 48
    .line 49
    .line 50
    move-result v9

    .line 51
    const-string v10, "instance_id"

    .line 52
    .line 53
    const-string v11, "characteristic_uuid"

    .line 54
    .line 55
    if-eqz v9, :cond_1

    .line 56
    .line 57
    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v9

    .line 61
    check-cast v9, Landroid/bluetooth/BluetoothGattDescriptor;

    .line 62
    .line 63
    invoke-virtual {v9}, Landroid/bluetooth/BluetoothGattDescriptor;->getCharacteristic()Landroid/bluetooth/BluetoothGattCharacteristic;

    .line 64
    .line 65
    .line 66
    move-result-object v12

    .line 67
    invoke-static {v0, v12}, LA2/l;->p(Landroid/bluetooth/BluetoothGatt;Landroid/bluetooth/BluetoothGattCharacteristic;)Landroid/bluetooth/BluetoothGattService;

    .line 68
    .line 69
    .line 70
    move-result-object v12

    .line 71
    new-instance v13, Ljava/util/HashMap;

    .line 72
    .line 73
    invoke-direct {v13}, Ljava/util/HashMap;-><init>()V

    .line 74
    .line 75
    .line 76
    invoke-virtual {p0}, Landroid/bluetooth/BluetoothDevice;->getAddress()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v14

    .line 80
    invoke-virtual {v13, v4, v14}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    if-eqz v12, :cond_0

    .line 84
    .line 85
    invoke-virtual {v12}, Landroid/bluetooth/BluetoothGattService;->getUuid()Ljava/util/UUID;

    .line 86
    .line 87
    .line 88
    move-result-object v12

    .line 89
    invoke-static {v12}, LA2/l;->x(Ljava/util/UUID;)Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v12

    .line 93
    invoke-virtual {v13, v5, v12}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    :cond_0
    invoke-virtual {v9}, Landroid/bluetooth/BluetoothGattDescriptor;->getCharacteristic()Landroid/bluetooth/BluetoothGattCharacteristic;

    .line 97
    .line 98
    .line 99
    move-result-object v12

    .line 100
    invoke-virtual {v12}, Landroid/bluetooth/BluetoothGattCharacteristic;->getService()Landroid/bluetooth/BluetoothGattService;

    .line 101
    .line 102
    .line 103
    move-result-object v12

    .line 104
    invoke-virtual {v12}, Landroid/bluetooth/BluetoothGattService;->getUuid()Ljava/util/UUID;

    .line 105
    .line 106
    .line 107
    move-result-object v12

    .line 108
    invoke-static {v12}, LA2/l;->x(Ljava/util/UUID;)Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v12

    .line 112
    invoke-virtual {v13, v6, v12}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    invoke-virtual {v9}, Landroid/bluetooth/BluetoothGattDescriptor;->getUuid()Ljava/util/UUID;

    .line 116
    .line 117
    .line 118
    move-result-object v12

    .line 119
    invoke-static {v12}, LA2/l;->x(Ljava/util/UUID;)Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v12

    .line 123
    const-string v14, "descriptor_uuid"

    .line 124
    .line 125
    invoke-virtual {v13, v14, v12}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    invoke-virtual {v9}, Landroid/bluetooth/BluetoothGattDescriptor;->getCharacteristic()Landroid/bluetooth/BluetoothGattCharacteristic;

    .line 129
    .line 130
    .line 131
    move-result-object v12

    .line 132
    invoke-virtual {v12}, Landroid/bluetooth/BluetoothGattCharacteristic;->getUuid()Ljava/util/UUID;

    .line 133
    .line 134
    .line 135
    move-result-object v12

    .line 136
    invoke-static {v12}, LA2/l;->x(Ljava/util/UUID;)Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v12

    .line 140
    invoke-virtual {v13, v11, v12}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    invoke-virtual {v9}, Landroid/bluetooth/BluetoothGattDescriptor;->getCharacteristic()Landroid/bluetooth/BluetoothGattCharacteristic;

    .line 144
    .line 145
    .line 146
    move-result-object v9

    .line 147
    invoke-static {v9}, LA2/l;->n(Landroid/bluetooth/BluetoothGattCharacteristic;)I

    .line 148
    .line 149
    .line 150
    move-result v9

    .line 151
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 152
    .line 153
    .line 154
    move-result-object v9

    .line 155
    invoke-virtual {v13, v10, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 156
    .line 157
    .line 158
    invoke-virtual {v7, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 159
    .line 160
    .line 161
    goto :goto_1

    .line 162
    :cond_1
    invoke-static {v0, v3}, LA2/l;->p(Landroid/bluetooth/BluetoothGatt;Landroid/bluetooth/BluetoothGattCharacteristic;)Landroid/bluetooth/BluetoothGattService;

    .line 163
    .line 164
    .line 165
    move-result-object v8

    .line 166
    new-instance v9, Ljava/util/HashMap;

    .line 167
    .line 168
    invoke-direct {v9}, Ljava/util/HashMap;-><init>()V

    .line 169
    .line 170
    .line 171
    invoke-virtual {p0}, Landroid/bluetooth/BluetoothDevice;->getAddress()Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object v12

    .line 175
    invoke-virtual {v9, v4, v12}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 176
    .line 177
    .line 178
    if-eqz v8, :cond_2

    .line 179
    .line 180
    invoke-virtual {v8}, Landroid/bluetooth/BluetoothGattService;->getUuid()Ljava/util/UUID;

    .line 181
    .line 182
    .line 183
    move-result-object v4

    .line 184
    invoke-static {v4}, LA2/l;->x(Ljava/util/UUID;)Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object v4

    .line 188
    invoke-virtual {v9, v5, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 189
    .line 190
    .line 191
    :cond_2
    invoke-virtual {v3}, Landroid/bluetooth/BluetoothGattCharacteristic;->getService()Landroid/bluetooth/BluetoothGattService;

    .line 192
    .line 193
    .line 194
    move-result-object v4

    .line 195
    invoke-virtual {v4}, Landroid/bluetooth/BluetoothGattService;->getUuid()Ljava/util/UUID;

    .line 196
    .line 197
    .line 198
    move-result-object v4

    .line 199
    invoke-static {v4}, LA2/l;->x(Ljava/util/UUID;)Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    move-result-object v4

    .line 203
    invoke-virtual {v9, v6, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 204
    .line 205
    .line 206
    invoke-virtual {v3}, Landroid/bluetooth/BluetoothGattCharacteristic;->getUuid()Ljava/util/UUID;

    .line 207
    .line 208
    .line 209
    move-result-object v4

    .line 210
    invoke-static {v4}, LA2/l;->x(Ljava/util/UUID;)Ljava/lang/String;

    .line 211
    .line 212
    .line 213
    move-result-object v4

    .line 214
    invoke-virtual {v9, v11, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 215
    .line 216
    .line 217
    invoke-static {v3}, LA2/l;->n(Landroid/bluetooth/BluetoothGattCharacteristic;)I

    .line 218
    .line 219
    .line 220
    move-result v4

    .line 221
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 222
    .line 223
    .line 224
    move-result-object v4

    .line 225
    invoke-virtual {v9, v10, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 226
    .line 227
    .line 228
    const-string v4, "descriptors"

    .line 229
    .line 230
    invoke-virtual {v9, v4, v7}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 231
    .line 232
    .line 233
    invoke-virtual {v3}, Landroid/bluetooth/BluetoothGattCharacteristic;->getProperties()I

    .line 234
    .line 235
    .line 236
    move-result v3

    .line 237
    new-instance v4, Ljava/util/HashMap;

    .line 238
    .line 239
    invoke-direct {v4}, Ljava/util/HashMap;-><init>()V

    .line 240
    .line 241
    .line 242
    and-int/lit8 v5, v3, 0x1

    .line 243
    .line 244
    const/4 v6, 0x0

    .line 245
    const/4 v7, 0x1

    .line 246
    if-eqz v5, :cond_3

    .line 247
    .line 248
    move v5, v7

    .line 249
    goto :goto_2

    .line 250
    :cond_3
    move v5, v6

    .line 251
    :goto_2
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 252
    .line 253
    .line 254
    move-result-object v5

    .line 255
    const-string v8, "broadcast"

    .line 256
    .line 257
    invoke-virtual {v4, v8, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 258
    .line 259
    .line 260
    and-int/lit8 v5, v3, 0x2

    .line 261
    .line 262
    if-eqz v5, :cond_4

    .line 263
    .line 264
    move v5, v7

    .line 265
    goto :goto_3

    .line 266
    :cond_4
    move v5, v6

    .line 267
    :goto_3
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 268
    .line 269
    .line 270
    move-result-object v5

    .line 271
    const-string v8, "read"

    .line 272
    .line 273
    invoke-virtual {v4, v8, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 274
    .line 275
    .line 276
    and-int/lit8 v5, v3, 0x4

    .line 277
    .line 278
    if-eqz v5, :cond_5

    .line 279
    .line 280
    move v5, v7

    .line 281
    goto :goto_4

    .line 282
    :cond_5
    move v5, v6

    .line 283
    :goto_4
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 284
    .line 285
    .line 286
    move-result-object v5

    .line 287
    const-string v8, "write_without_response"

    .line 288
    .line 289
    invoke-virtual {v4, v8, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 290
    .line 291
    .line 292
    and-int/lit8 v5, v3, 0x8

    .line 293
    .line 294
    if-eqz v5, :cond_6

    .line 295
    .line 296
    move v5, v7

    .line 297
    goto :goto_5

    .line 298
    :cond_6
    move v5, v6

    .line 299
    :goto_5
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 300
    .line 301
    .line 302
    move-result-object v5

    .line 303
    const-string v8, "write"

    .line 304
    .line 305
    invoke-virtual {v4, v8, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 306
    .line 307
    .line 308
    and-int/lit8 v5, v3, 0x10

    .line 309
    .line 310
    if-eqz v5, :cond_7

    .line 311
    .line 312
    move v5, v7

    .line 313
    goto :goto_6

    .line 314
    :cond_7
    move v5, v6

    .line 315
    :goto_6
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 316
    .line 317
    .line 318
    move-result-object v5

    .line 319
    const-string v8, "notify"

    .line 320
    .line 321
    invoke-virtual {v4, v8, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 322
    .line 323
    .line 324
    and-int/lit8 v5, v3, 0x20

    .line 325
    .line 326
    if-eqz v5, :cond_8

    .line 327
    .line 328
    move v5, v7

    .line 329
    goto :goto_7

    .line 330
    :cond_8
    move v5, v6

    .line 331
    :goto_7
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 332
    .line 333
    .line 334
    move-result-object v5

    .line 335
    const-string v8, "indicate"

    .line 336
    .line 337
    invoke-virtual {v4, v8, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 338
    .line 339
    .line 340
    and-int/lit8 v5, v3, 0x40

    .line 341
    .line 342
    if-eqz v5, :cond_9

    .line 343
    .line 344
    move v5, v7

    .line 345
    goto :goto_8

    .line 346
    :cond_9
    move v5, v6

    .line 347
    :goto_8
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 348
    .line 349
    .line 350
    move-result-object v5

    .line 351
    const-string v8, "authenticated_signed_writes"

    .line 352
    .line 353
    invoke-virtual {v4, v8, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 354
    .line 355
    .line 356
    and-int/lit16 v5, v3, 0x80

    .line 357
    .line 358
    if-eqz v5, :cond_a

    .line 359
    .line 360
    move v5, v7

    .line 361
    goto :goto_9

    .line 362
    :cond_a
    move v5, v6

    .line 363
    :goto_9
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 364
    .line 365
    .line 366
    move-result-object v5

    .line 367
    const-string v8, "extended_properties"

    .line 368
    .line 369
    invoke-virtual {v4, v8, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 370
    .line 371
    .line 372
    and-int/lit16 v5, v3, 0x100

    .line 373
    .line 374
    if-eqz v5, :cond_b

    .line 375
    .line 376
    move v5, v7

    .line 377
    goto :goto_a

    .line 378
    :cond_b
    move v5, v6

    .line 379
    :goto_a
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 380
    .line 381
    .line 382
    move-result-object v5

    .line 383
    const-string v8, "notify_encryption_required"

    .line 384
    .line 385
    invoke-virtual {v4, v8, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 386
    .line 387
    .line 388
    and-int/lit16 v3, v3, 0x200

    .line 389
    .line 390
    if-eqz v3, :cond_c

    .line 391
    .line 392
    move v6, v7

    .line 393
    :cond_c
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 394
    .line 395
    .line 396
    move-result-object v3

    .line 397
    const-string v5, "indicate_encryption_required"

    .line 398
    .line 399
    invoke-virtual {v4, v5, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 400
    .line 401
    .line 402
    const-string v3, "properties"

    .line 403
    .line 404
    invoke-virtual {v9, v3, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 405
    .line 406
    .line 407
    invoke-virtual {v1, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 408
    .line 409
    .line 410
    goto/16 :goto_0

    .line 411
    .line 412
    :cond_d
    new-instance v0, Ljava/util/HashMap;

    .line 413
    .line 414
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 415
    .line 416
    .line 417
    invoke-virtual {p0}, Landroid/bluetooth/BluetoothDevice;->getAddress()Ljava/lang/String;

    .line 418
    .line 419
    .line 420
    move-result-object p0

    .line 421
    invoke-virtual {v0, v4, p0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 422
    .line 423
    .line 424
    if-eqz p2, :cond_e

    .line 425
    .line 426
    invoke-virtual/range {p2 .. p2}, Landroid/bluetooth/BluetoothGattService;->getUuid()Ljava/util/UUID;

    .line 427
    .line 428
    .line 429
    move-result-object p0

    .line 430
    invoke-static {p0}, LA2/l;->x(Ljava/util/UUID;)Ljava/lang/String;

    .line 431
    .line 432
    .line 433
    move-result-object p0

    .line 434
    invoke-virtual {v0, v5, p0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 435
    .line 436
    .line 437
    :cond_e
    invoke-virtual/range {p1 .. p1}, Landroid/bluetooth/BluetoothGattService;->getUuid()Ljava/util/UUID;

    .line 438
    .line 439
    .line 440
    move-result-object p0

    .line 441
    invoke-static {p0}, LA2/l;->x(Ljava/util/UUID;)Ljava/lang/String;

    .line 442
    .line 443
    .line 444
    move-result-object p0

    .line 445
    invoke-virtual {v0, v6, p0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 446
    .line 447
    .line 448
    const-string p0, "characteristics"

    .line 449
    .line 450
    invoke-virtual {v0, p0, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 451
    .line 452
    .line 453
    return-object v0
.end method

.method public static j(I)I
    .locals 1

    .line 1
    if-eqz p0, :cond_1

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    if-eq p0, v0, :cond_0

    .line 5
    .line 6
    const/4 p0, 0x2

    .line 7
    return p0

    .line 8
    :cond_0
    return v0

    .line 9
    :cond_1
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public static m(Ljava/lang/String;Ljava/util/List;)Landroid/bluetooth/BluetoothGattDescriptor;
    .locals 3

    .line 1
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    :cond_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Landroid/bluetooth/BluetoothGattDescriptor;

    .line 16
    .line 17
    invoke-virtual {v0}, Landroid/bluetooth/BluetoothGattDescriptor;->getUuid()Ljava/util/UUID;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-static {v1}, LA2/l;->w(Ljava/lang/Object;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-static {p0}, LA2/l;->w(Ljava/lang/Object;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-eqz v1, :cond_0

    .line 34
    .line 35
    return-object v0

    .line 36
    :cond_1
    const/4 p0, 0x0

    .line 37
    return-object p0
.end method

.method public static n(Landroid/bluetooth/BluetoothGattCharacteristic;)I
    .locals 7

    .line 1
    invoke-virtual {p0}, Landroid/bluetooth/BluetoothGattCharacteristic;->getService()Landroid/bluetooth/BluetoothGattService;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    return v1

    .line 9
    :cond_0
    invoke-virtual {p0}, Landroid/bluetooth/BluetoothGattCharacteristic;->getUuid()Ljava/util/UUID;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-virtual {v0}, Landroid/bluetooth/BluetoothGattService;->getCharacteristics()Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    const/4 v3, 0x0

    .line 22
    move v4, v1

    .line 23
    :cond_1
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 24
    .line 25
    .line 26
    move-result v5

    .line 27
    if-eqz v5, :cond_2

    .line 28
    .line 29
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v5

    .line 33
    check-cast v5, Landroid/bluetooth/BluetoothGattCharacteristic;

    .line 34
    .line 35
    invoke-virtual {v5}, Landroid/bluetooth/BluetoothGattCharacteristic;->getUuid()Ljava/util/UUID;

    .line 36
    .line 37
    .line 38
    move-result-object v6

    .line 39
    invoke-virtual {v2, v6}, Ljava/util/UUID;->equals(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v6

    .line 43
    if-eqz v6, :cond_1

    .line 44
    .line 45
    add-int/lit8 v4, v4, 0x1

    .line 46
    .line 47
    if-ne v5, p0, :cond_1

    .line 48
    .line 49
    invoke-virtual {v5}, Landroid/bluetooth/BluetoothGattCharacteristic;->getInstanceId()I

    .line 50
    .line 51
    .line 52
    move-result v3

    .line 53
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    goto :goto_0

    .line 58
    :cond_2
    const/4 p0, 0x1

    .line 59
    if-le v4, p0, :cond_3

    .line 60
    .line 61
    if-eqz v3, :cond_3

    .line 62
    .line 63
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 64
    .line 65
    .line 66
    move-result p0

    .line 67
    return p0

    .line 68
    :cond_3
    return v1
.end method

.method public static p(Landroid/bluetooth/BluetoothGatt;Landroid/bluetooth/BluetoothGattCharacteristic;)Landroid/bluetooth/BluetoothGattService;
    .locals 5

    .line 1
    invoke-virtual {p1}, Landroid/bluetooth/BluetoothGattCharacteristic;->getService()Landroid/bluetooth/BluetoothGattService;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Landroid/bluetooth/BluetoothGattService;->getType()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    return-object v1

    .line 13
    :cond_0
    invoke-virtual {p0}, Landroid/bluetooth/BluetoothGatt;->getServices()Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    :cond_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_3

    .line 26
    .line 27
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    check-cast v0, Landroid/bluetooth/BluetoothGattService;

    .line 32
    .line 33
    invoke-virtual {v0}, Landroid/bluetooth/BluetoothGattService;->getIncludedServices()Ljava/util/List;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    :cond_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 42
    .line 43
    .line 44
    move-result v3

    .line 45
    if-eqz v3, :cond_1

    .line 46
    .line 47
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    check-cast v3, Landroid/bluetooth/BluetoothGattService;

    .line 52
    .line 53
    invoke-virtual {v3}, Landroid/bluetooth/BluetoothGattService;->getUuid()Ljava/util/UUID;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    invoke-virtual {p1}, Landroid/bluetooth/BluetoothGattService;->getUuid()Ljava/util/UUID;

    .line 58
    .line 59
    .line 60
    move-result-object v4

    .line 61
    invoke-virtual {v3, v4}, Ljava/util/UUID;->equals(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result v3

    .line 65
    if-eqz v3, :cond_2

    .line 66
    .line 67
    return-object v0

    .line 68
    :cond_3
    return-object v1
.end method

.method public static r(Ljava/lang/String;Ljava/util/List;)Landroid/bluetooth/BluetoothGattService;
    .locals 3

    .line 1
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    :cond_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Landroid/bluetooth/BluetoothGattService;

    .line 16
    .line 17
    invoke-virtual {v0}, Landroid/bluetooth/BluetoothGattService;->getUuid()Ljava/util/UUID;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-static {v1}, LA2/l;->w(Ljava/lang/Object;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-static {p0}, LA2/l;->w(Ljava/lang/Object;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-eqz v1, :cond_0

    .line 34
    .line 35
    return-object v0

    .line 36
    :cond_1
    const/4 p0, 0x0

    .line 37
    return-object p0
.end method

.method public static u(Landroid/bluetooth/BluetoothGatt;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)LT2/d;
    .locals 4

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    const/4 v0, 0x0

    .line 6
    :goto_0
    if-nez p1, :cond_1

    .line 7
    .line 8
    move-object p1, p2

    .line 9
    :cond_1
    invoke-virtual {p0}, Landroid/bluetooth/BluetoothGatt;->getServices()Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-static {p1, p0}, LA2/l;->r(Ljava/lang/String;Ljava/util/List;)Landroid/bluetooth/BluetoothGattService;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    const/4 v1, 0x0

    .line 18
    if-nez p0, :cond_2

    .line 19
    .line 20
    new-instance p0, LT2/d;

    .line 21
    .line 22
    const-string p2, "primary service not found \'"

    .line 23
    .line 24
    const-string p3, "\'"

    .line 25
    .line 26
    invoke-static {p2, p1, p3}, Lq/a;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    const/4 p2, 0x1

    .line 31
    invoke-direct {p0, p2, v1, p1}, LT2/d;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    return-object p0

    .line 35
    :cond_2
    const-string v2, "\')"

    .line 36
    .line 37
    if-eqz v0, :cond_3

    .line 38
    .line 39
    invoke-virtual {p0}, Landroid/bluetooth/BluetoothGattService;->getIncludedServices()Ljava/util/List;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-static {p2, v0}, LA2/l;->r(Ljava/lang/String;Ljava/util/List;)Landroid/bluetooth/BluetoothGattService;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    if-nez v0, :cond_4

    .line 48
    .line 49
    new-instance p0, LT2/d;

    .line 50
    .line 51
    new-instance p3, Ljava/lang/StringBuilder;

    .line 52
    .line 53
    const-string p4, "secondary service not found \'"

    .line 54
    .line 55
    invoke-direct {p3, p4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    const-string p2, "\' (primary service \'"

    .line 62
    .line 63
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    invoke-virtual {p3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    const/4 p2, 0x1

    .line 77
    invoke-direct {p0, p2, v1, p1}, LT2/d;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    return-object p0

    .line 81
    :cond_3
    move-object v0, v1

    .line 82
    :cond_4
    if-eqz v0, :cond_5

    .line 83
    .line 84
    move-object p0, v0

    .line 85
    :cond_5
    invoke-virtual {p0}, Landroid/bluetooth/BluetoothGattService;->getCharacteristics()Ljava/util/List;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 90
    .line 91
    .line 92
    move-result-object p0

    .line 93
    :cond_6
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 94
    .line 95
    .line 96
    move-result p1

    .line 97
    if-eqz p1, :cond_7

    .line 98
    .line 99
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    check-cast p1, Landroid/bluetooth/BluetoothGattCharacteristic;

    .line 104
    .line 105
    invoke-virtual {p1}, Landroid/bluetooth/BluetoothGattCharacteristic;->getUuid()Ljava/util/UUID;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    invoke-static {v0}, LA2/l;->w(Ljava/lang/Object;)Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    invoke-static {p3}, LA2/l;->w(Ljava/lang/Object;)Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v3

    .line 117
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 118
    .line 119
    .line 120
    move-result v0

    .line 121
    if-eqz v0, :cond_6

    .line 122
    .line 123
    invoke-static {p1}, LA2/l;->n(Landroid/bluetooth/BluetoothGattCharacteristic;)I

    .line 124
    .line 125
    .line 126
    move-result v0

    .line 127
    invoke-virtual {p4}, Ljava/lang/Integer;->intValue()I

    .line 128
    .line 129
    .line 130
    move-result v3

    .line 131
    if-ne v0, v3, :cond_6

    .line 132
    .line 133
    goto :goto_1

    .line 134
    :cond_7
    move-object p1, v1

    .line 135
    :goto_1
    if-nez p1, :cond_8

    .line 136
    .line 137
    new-instance p0, LT2/d;

    .line 138
    .line 139
    new-instance p1, Ljava/lang/StringBuilder;

    .line 140
    .line 141
    const-string p4, "characteristic not found in service (chr: \'"

    .line 142
    .line 143
    invoke-direct {p1, p4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 147
    .line 148
    .line 149
    const-string p3, "\' svc: \'"

    .line 150
    .line 151
    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 152
    .line 153
    .line 154
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 155
    .line 156
    .line 157
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 158
    .line 159
    .line 160
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object p1

    .line 164
    const/4 p2, 0x1

    .line 165
    invoke-direct {p0, p2, v1, p1}, LT2/d;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 166
    .line 167
    .line 168
    return-object p0

    .line 169
    :cond_8
    new-instance p0, LT2/d;

    .line 170
    .line 171
    const/4 p2, 0x1

    .line 172
    invoke-direct {p0, p2, p1, v1}, LT2/d;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 173
    .line 174
    .line 175
    return-object p0
.end method

.method public static w(Ljava/lang/Object;)Ljava/lang/String;
    .locals 3

    .line 1
    instance-of v0, p0, Ljava/util/UUID;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    instance-of v0, p0, Ljava/lang/String;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 11
    .line 12
    const-string v0, "input must be UUID or String"

    .line 13
    .line 14
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    throw p0

    .line 18
    :cond_1
    :goto_0
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    const/4 v1, 0x4

    .line 27
    const-string v2, "-0000-1000-8000-00805f9b34fb"

    .line 28
    .line 29
    if-ne v0, v1, :cond_2

    .line 30
    .line 31
    new-instance v0, Ljava/lang/StringBuilder;

    .line 32
    .line 33
    const-string v1, "0000"

    .line 34
    .line 35
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    invoke-virtual {p0}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    return-object p0

    .line 53
    :cond_2
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    const/16 v1, 0x8

    .line 58
    .line 59
    if-ne v0, v1, :cond_3

    .line 60
    .line 61
    invoke-virtual {p0, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    invoke-virtual {p0}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    return-object p0

    .line 70
    :cond_3
    invoke-virtual {p0}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    return-object p0
.end method

.method public static x(Ljava/util/UUID;)Ljava/lang/String;
    .locals 3

    .line 1
    invoke-static {p0}, LA2/l;->w(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const-string v0, "0000"

    .line 6
    .line 7
    invoke-virtual {p0, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const-string v1, "-0000-1000-8000-00805f9b34fb"

    .line 12
    .line 13
    invoke-virtual {p0, v1}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    const/16 v2, 0x8

    .line 18
    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    if-eqz v1, :cond_0

    .line 22
    .line 23
    const/4 v0, 0x4

    .line 24
    invoke-virtual {p0, v0, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    return-object p0

    .line 29
    :cond_0
    if-eqz v1, :cond_1

    .line 30
    .line 31
    const/4 v0, 0x0

    .line 32
    invoke-virtual {p0, v0, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    :cond_1
    return-object p0
.end method


# virtual methods
.method public final a(IILandroid/content/Intent;)Z
    .locals 2

    .line 1
    const/16 p3, 0x3332

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-ne p1, p3, :cond_1

    .line 5
    .line 6
    new-instance p1, Ljava/util/HashMap;

    .line 7
    .line 8
    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    .line 9
    .line 10
    .line 11
    const/4 p3, -0x1

    .line 12
    const/4 v1, 0x1

    .line 13
    if-ne p2, p3, :cond_0

    .line 14
    .line 15
    move v0, v1

    .line 16
    :cond_0
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    const-string p3, "user_accepted"

    .line 21
    .line 22
    invoke-virtual {p1, p3, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    const-string p2, "OnTurnOnResponse"

    .line 26
    .line 27
    invoke-virtual {p0, p2, p1}, LA2/l;->s(Ljava/lang/String;Ljava/util/HashMap;)V

    .line 28
    .line 29
    .line 30
    return v1

    .line 31
    :cond_1
    return v0
.end method

.method public final b(I[Ljava/lang/String;[I)Z
    .locals 4

    .line 1
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, LA2/l;->D:Ljava/util/HashMap;

    .line 6
    .line 7
    invoke-virtual {v1, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, LA2/k;

    .line 12
    .line 13
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {v1, p1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    const/4 p1, 0x0

    .line 21
    if-eqz v0, :cond_2

    .line 22
    .line 23
    array-length v1, p3

    .line 24
    if-lez v1, :cond_2

    .line 25
    .line 26
    move v1, p1

    .line 27
    :goto_0
    array-length v2, p3

    .line 28
    const/4 v3, 0x1

    .line 29
    if-ge v1, v2, :cond_1

    .line 30
    .line 31
    aget v2, p3, v1

    .line 32
    .line 33
    if-eqz v2, :cond_0

    .line 34
    .line 35
    aget-object p2, p2, v1

    .line 36
    .line 37
    invoke-interface {v0, p2, p1}, LA2/k;->a(Ljava/lang/String;Z)V

    .line 38
    .line 39
    .line 40
    return v3

    .line 41
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_1
    const/4 p1, 0x0

    .line 45
    invoke-interface {v0, p1, v3}, LA2/k;->a(Ljava/lang/String;Z)V

    .line 46
    .line 47
    .line 48
    return v3

    .line 49
    :cond_2
    return p1
.end method

.method public final k(Ljava/lang/String;)V
    .locals 8

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "disconnectAllDevices("

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    const-string v1, ")"

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    const/4 v1, 0x5

    .line 21
    invoke-virtual {p0, v1, v0}, LA2/l;->v(ILjava/lang/String;)V

    .line 22
    .line 23
    .line 24
    new-instance v0, Ljava/util/HashMap;

    .line 25
    .line 26
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 27
    .line 28
    .line 29
    iget-object v2, p0, LA2/l;->s:Ljava/util/concurrent/ConcurrentHashMap;

    .line 30
    .line 31
    invoke-virtual {v0, v2}, Ljava/util/HashMap;->putAll(Ljava/util/Map;)V

    .line 32
    .line 33
    .line 34
    iget-object v3, p0, LA2/l;->x:Ljava/util/concurrent/ConcurrentHashMap;

    .line 35
    .line 36
    invoke-virtual {v0, v3}, Ljava/util/HashMap;->putAll(Ljava/util/Map;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 48
    .line 49
    .line 50
    move-result v4

    .line 51
    if-eqz v4, :cond_1

    .line 52
    .line 53
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v4

    .line 57
    check-cast v4, Landroid/bluetooth/BluetoothGatt;

    .line 58
    .line 59
    const-string v5, "adapterTurnOff"

    .line 60
    .line 61
    if-ne p1, v5, :cond_0

    .line 62
    .line 63
    iget-object v5, p0, LA2/l;->J:LA2/i;

    .line 64
    .line 65
    const/4 v6, 0x0

    .line 66
    invoke-virtual {v5, v4, v6, v6}, LA2/i;->onConnectionStateChange(Landroid/bluetooth/BluetoothGatt;II)V

    .line 67
    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_0
    invoke-virtual {v4}, Landroid/bluetooth/BluetoothGatt;->getDevice()Landroid/bluetooth/BluetoothDevice;

    .line 71
    .line 72
    .line 73
    move-result-object v5

    .line 74
    invoke-virtual {v5}, Landroid/bluetooth/BluetoothDevice;->getAddress()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v5

    .line 78
    new-instance v6, Ljava/lang/StringBuilder;

    .line 79
    .line 80
    const-string v7, "calling disconnect: "

    .line 81
    .line 82
    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v6

    .line 92
    invoke-virtual {p0, v1, v6}, LA2/l;->v(ILjava/lang/String;)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {v4}, Landroid/bluetooth/BluetoothGatt;->disconnect()V

    .line 96
    .line 97
    .line 98
    new-instance v6, Ljava/lang/StringBuilder;

    .line 99
    .line 100
    const-string v7, "calling close: "

    .line 101
    .line 102
    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v5

    .line 112
    invoke-virtual {p0, v1, v5}, LA2/l;->v(ILjava/lang/String;)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {v4}, Landroid/bluetooth/BluetoothGatt;->close()V

    .line 116
    .line 117
    .line 118
    goto :goto_0

    .line 119
    :cond_1
    invoke-virtual {v2}, Ljava/util/concurrent/ConcurrentHashMap;->clear()V

    .line 120
    .line 121
    .line 122
    iget-object p1, p0, LA2/l;->t:Ljava/util/concurrent/ConcurrentHashMap;

    .line 123
    .line 124
    invoke-virtual {p1}, Ljava/util/concurrent/ConcurrentHashMap;->clear()V

    .line 125
    .line 126
    .line 127
    iget-object p1, p0, LA2/l;->u:Ljava/util/concurrent/ConcurrentHashMap;

    .line 128
    .line 129
    invoke-virtual {p1}, Ljava/util/concurrent/ConcurrentHashMap;->clear()V

    .line 130
    .line 131
    .line 132
    iget-object p1, p0, LA2/l;->v:Ljava/util/concurrent/ConcurrentHashMap;

    .line 133
    .line 134
    invoke-virtual {p1}, Ljava/util/concurrent/ConcurrentHashMap;->clear()V

    .line 135
    .line 136
    .line 137
    iget-object p1, p0, LA2/l;->w:Ljava/util/concurrent/ConcurrentHashMap;

    .line 138
    .line 139
    invoke-virtual {p1}, Ljava/util/concurrent/ConcurrentHashMap;->clear()V

    .line 140
    .line 141
    .line 142
    iget-object p1, p0, LA2/l;->y:Ljava/util/concurrent/ConcurrentHashMap;

    .line 143
    .line 144
    invoke-virtual {p1}, Ljava/util/concurrent/ConcurrentHashMap;->clear()V

    .line 145
    .line 146
    .line 147
    iget-object p1, p0, LA2/l;->z:Ljava/util/concurrent/ConcurrentHashMap;

    .line 148
    .line 149
    invoke-virtual {p1}, Ljava/util/concurrent/ConcurrentHashMap;->clear()V

    .line 150
    .line 151
    .line 152
    invoke-virtual {v3}, Ljava/util/concurrent/ConcurrentHashMap;->clear()V

    .line 153
    .line 154
    .line 155
    return-void
.end method

.method public final l(Ljava/util/ArrayList;LA2/k;)V
    .locals 4

    .line 1
    iget-object v0, p0, LA2/l;->k:Landroid/app/Application;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    const-string p1, "Application Context is null"

    .line 7
    .line 8
    invoke-interface {p2, p1, v1}, LA2/k;->a(Ljava/lang/String;Z)V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 13
    .line 14
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    :cond_1
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    if-eqz v2, :cond_2

    .line 26
    .line 27
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    check-cast v2, Ljava/lang/String;

    .line 32
    .line 33
    if-eqz v2, :cond_1

    .line 34
    .line 35
    iget-object v3, p0, LA2/l;->k:Landroid/app/Application;

    .line 36
    .line 37
    invoke-static {v3, v2}, Lk2/a;->h(Landroid/content/Context;Ljava/lang/String;)I

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    if-eqz v3, :cond_1

    .line 42
    .line 43
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_2
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    const/4 v2, 0x0

    .line 52
    const/4 v3, 0x1

    .line 53
    if-eqz p1, :cond_3

    .line 54
    .line 55
    invoke-interface {p2, v2, v3}, LA2/k;->a(Ljava/lang/String;Z)V

    .line 56
    .line 57
    .line 58
    return-void

    .line 59
    :cond_3
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 60
    .line 61
    .line 62
    move-result p1

    .line 63
    if-eqz p1, :cond_4

    .line 64
    .line 65
    invoke-interface {p2, v2, v3}, LA2/k;->a(Ljava/lang/String;Z)V

    .line 66
    .line 67
    .line 68
    return-void

    .line 69
    :cond_4
    iget p1, p0, LA2/l;->E:I

    .line 70
    .line 71
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    iget-object v2, p0, LA2/l;->D:Ljava/util/HashMap;

    .line 76
    .line 77
    invoke-virtual {v2, p1, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    iget-object p1, p0, LA2/l;->q:Le3/b;

    .line 81
    .line 82
    check-cast p1, Lk/W0;

    .line 83
    .line 84
    iget-object p1, p1, Lk/W0;->k:Landroid/content/Context;

    .line 85
    .line 86
    check-cast p1, Landroid/app/Activity;

    .line 87
    .line 88
    new-array p2, v1, [Ljava/lang/String;

    .line 89
    .line 90
    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object p2

    .line 94
    check-cast p2, [Ljava/lang/String;

    .line 95
    .line 96
    iget v0, p0, LA2/l;->E:I

    .line 97
    .line 98
    invoke-static {p1, p2, v0}, Lk2/a;->E(Landroid/app/Activity;[Ljava/lang/String;I)V

    .line 99
    .line 100
    .line 101
    iget p1, p0, LA2/l;->E:I

    .line 102
    .line 103
    add-int/2addr p1, v3

    .line 104
    iput p1, p0, LA2/l;->E:I

    .line 105
    .line 106
    return-void
.end method

.method public final o(ILjava/lang/String;Z)I
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    const/16 v1, 0x200

    .line 3
    .line 4
    if-eq p1, v0, :cond_1

    .line 5
    .line 6
    if-nez p3, :cond_0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    return v1

    .line 10
    :cond_1
    :goto_0
    iget-object p1, p0, LA2/l;->w:Ljava/util/concurrent/ConcurrentHashMap;

    .line 11
    .line 12
    invoke-virtual {p1, p2}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    check-cast p1, Ljava/lang/Integer;

    .line 17
    .line 18
    if-nez p1, :cond_2

    .line 19
    .line 20
    const/16 p1, 0x17

    .line 21
    .line 22
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    :cond_2
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    add-int/lit8 p1, p1, -0x3

    .line 31
    .line 32
    invoke-static {p1, v1}, Ljava/lang/Math;->min(II)I

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    return p1
.end method

.method public final onAttachedToActivity(Le3/b;)V
    .locals 2

    .line 1
    const/4 v0, 0x5

    .line 2
    const-string v1, "onAttachedToActivity"

    .line 3
    .line 4
    invoke-virtual {p0, v0, v1}, LA2/l;->v(ILjava/lang/String;)V

    .line 5
    .line 6
    .line 7
    iput-object p1, p0, LA2/l;->q:Le3/b;

    .line 8
    .line 9
    check-cast p1, Lk/W0;

    .line 10
    .line 11
    invoke-virtual {p1, p0}, Lk/W0;->b(Lh3/s;)V

    .line 12
    .line 13
    .line 14
    iget-object p1, p0, LA2/l;->q:Le3/b;

    .line 15
    .line 16
    check-cast p1, Lk/W0;

    .line 17
    .line 18
    invoke-virtual {p1, p0}, Lk/W0;->a(Lh3/r;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final onAttachedToEngine(Ld3/a;)V
    .locals 2

    .line 1
    const/4 v0, 0x5

    .line 2
    const-string v1, "onAttachedToEngine"

    .line 3
    .line 4
    invoke-virtual {p0, v0, v1}, LA2/l;->v(ILjava/lang/String;)V

    .line 5
    .line 6
    .line 7
    iput-object p1, p0, LA2/l;->p:Ld3/a;

    .line 8
    .line 9
    iget-object v0, p1, Ld3/a;->a:Landroid/content/Context;

    .line 10
    .line 11
    check-cast v0, Landroid/app/Application;

    .line 12
    .line 13
    iput-object v0, p0, LA2/l;->k:Landroid/app/Application;

    .line 14
    .line 15
    new-instance v0, Lh3/p;

    .line 16
    .line 17
    iget-object p1, p1, Ld3/a;->b:Lh3/f;

    .line 18
    .line 19
    const-string v1, "flutter_blue_plus/methods"

    .line 20
    .line 21
    invoke-direct {v0, p1, v1}, Lh3/p;-><init>(Lh3/f;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    iput-object v0, p0, LA2/l;->l:Lh3/p;

    .line 25
    .line 26
    invoke-virtual {v0, p0}, Lh3/p;->b(Lh3/n;)V

    .line 27
    .line 28
    .line 29
    new-instance p1, Landroid/content/IntentFilter;

    .line 30
    .line 31
    const-string v0, "android.bluetooth.adapter.action.STATE_CHANGED"

    .line 32
    .line 33
    invoke-direct {p1, v0}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    iget-object v0, p0, LA2/l;->k:Landroid/app/Application;

    .line 37
    .line 38
    iget-object v1, p0, LA2/l;->F:LA2/g;

    .line 39
    .line 40
    invoke-virtual {v0, v1, p1}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    .line 41
    .line 42
    .line 43
    new-instance p1, Landroid/content/IntentFilter;

    .line 44
    .line 45
    const-string v0, "android.bluetooth.device.action.PAIRING_REQUEST"

    .line 46
    .line 47
    invoke-direct {p1, v0}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    iget-object v0, p0, LA2/l;->k:Landroid/app/Application;

    .line 51
    .line 52
    iget-object v1, p0, LA2/l;->G:LA2/g;

    .line 53
    .line 54
    invoke-virtual {v0, v1, p1}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    .line 55
    .line 56
    .line 57
    new-instance p1, Landroid/content/IntentFilter;

    .line 58
    .line 59
    const-string v0, "android.bluetooth.device.action.BOND_STATE_CHANGED"

    .line 60
    .line 61
    invoke-direct {p1, v0}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    iget-object v0, p0, LA2/l;->k:Landroid/app/Application;

    .line 65
    .line 66
    iget-object v1, p0, LA2/l;->H:LA2/g;

    .line 67
    .line 68
    invoke-virtual {v0, v1, p1}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    .line 69
    .line 70
    .line 71
    return-void
.end method

.method public final onDetachedFromActivity()V
    .locals 2

    .line 1
    const/4 v0, 0x5

    .line 2
    const-string v1, "onDetachedFromActivity"

    .line 3
    .line 4
    invoke-virtual {p0, v0, v1}, LA2/l;->v(ILjava/lang/String;)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, LA2/l;->q:Le3/b;

    .line 8
    .line 9
    check-cast v0, Lk/W0;

    .line 10
    .line 11
    iget-object v0, v0, Lk/W0;->m:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v0, Ljava/util/HashSet;

    .line 14
    .line 15
    invoke-virtual {v0, p0}, Ljava/util/HashSet;->remove(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    const/4 v0, 0x0

    .line 19
    iput-object v0, p0, LA2/l;->q:Le3/b;

    .line 20
    .line 21
    return-void
.end method

.method public final onDetachedFromActivityForConfigChanges()V
    .locals 2

    .line 1
    const/4 v0, 0x5

    .line 2
    const-string v1, "onDetachedFromActivityForConfigChanges"

    .line 3
    .line 4
    invoke-virtual {p0, v0, v1}, LA2/l;->v(ILjava/lang/String;)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, LA2/l;->onDetachedFromActivity()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final onDetachedFromEngine(Ld3/a;)V
    .locals 4

    .line 1
    const/4 p1, 0x5

    .line 2
    const-string v0, "onDetachedFromEngine"

    .line 3
    .line 4
    invoke-virtual {p0, p1, v0}, LA2/l;->v(ILjava/lang/String;)V

    .line 5
    .line 6
    .line 7
    new-instance v1, Ljava/util/HashMap;

    .line 8
    .line 9
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 10
    .line 11
    .line 12
    const-string v2, "OnDetachedFromEngine"

    .line 13
    .line 14
    invoke-virtual {p0, v2, v1}, LA2/l;->s(Ljava/lang/String;Ljava/util/HashMap;)V

    .line 15
    .line 16
    .line 17
    const/4 v1, 0x0

    .line 18
    iput-object v1, p0, LA2/l;->p:Ld3/a;

    .line 19
    .line 20
    iget-object v2, p0, LA2/l;->n:Landroid/bluetooth/BluetoothAdapter;

    .line 21
    .line 22
    if-eqz v2, :cond_0

    .line 23
    .line 24
    iget-boolean v3, p0, LA2/l;->o:Z

    .line 25
    .line 26
    if-eqz v3, :cond_0

    .line 27
    .line 28
    invoke-virtual {v2}, Landroid/bluetooth/BluetoothAdapter;->getBluetoothLeScanner()Landroid/bluetooth/le/BluetoothLeScanner;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    if-eqz v2, :cond_0

    .line 33
    .line 34
    const-string v3, "calling stopScan (OnDetachedFromEngine)"

    .line 35
    .line 36
    invoke-virtual {p0, p1, v3}, LA2/l;->v(ILjava/lang/String;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0}, LA2/l;->q()Landroid/bluetooth/le/ScanCallback;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    invoke-virtual {v2, p1}, Landroid/bluetooth/le/BluetoothLeScanner;->stopScan(Landroid/bluetooth/le/ScanCallback;)V

    .line 44
    .line 45
    .line 46
    const/4 p1, 0x0

    .line 47
    iput-boolean p1, p0, LA2/l;->o:Z

    .line 48
    .line 49
    :cond_0
    invoke-virtual {p0, v0}, LA2/l;->k(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    iget-object p1, p0, LA2/l;->k:Landroid/app/Application;

    .line 53
    .line 54
    iget-object v0, p0, LA2/l;->H:LA2/g;

    .line 55
    .line 56
    invoke-virtual {p1, v0}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V

    .line 57
    .line 58
    .line 59
    iget-object p1, p0, LA2/l;->k:Landroid/app/Application;

    .line 60
    .line 61
    iget-object v0, p0, LA2/l;->G:LA2/g;

    .line 62
    .line 63
    invoke-virtual {p1, v0}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V

    .line 64
    .line 65
    .line 66
    iget-object p1, p0, LA2/l;->k:Landroid/app/Application;

    .line 67
    .line 68
    iget-object v0, p0, LA2/l;->F:LA2/g;

    .line 69
    .line 70
    invoke-virtual {p1, v0}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V

    .line 71
    .line 72
    .line 73
    iput-object v1, p0, LA2/l;->k:Landroid/app/Application;

    .line 74
    .line 75
    iget-object p1, p0, LA2/l;->l:Lh3/p;

    .line 76
    .line 77
    invoke-virtual {p1, v1}, Lh3/p;->b(Lh3/n;)V

    .line 78
    .line 79
    .line 80
    iput-object v1, p0, LA2/l;->l:Lh3/p;

    .line 81
    .line 82
    iput-object v1, p0, LA2/l;->n:Landroid/bluetooth/BluetoothAdapter;

    .line 83
    .line 84
    iput-object v1, p0, LA2/l;->m:Landroid/bluetooth/BluetoothManager;

    .line 85
    .line 86
    return-void
.end method

.method public final onMethodCall(Lh3/m;Lh3/o;)V
    .locals 49

    move-object/from16 v1, p0

    move-object/from16 v0, p1

    const/4 v2, 0x0

    .line 1
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    .line 2
    const-string v4, "connectedPeripherals: "

    const-string v5, "connectedPeripherals: "

    const-string v6, "gatt.writeCharacteristic() returned "

    const-string v7, "data longer than allowed. dataLen: "

    const-string v8, "descriptor not found on characteristic. (desc: "

    const-string v9, "gatt.writeDescriptor() returned "

    const-string v10, "data longer than mtu allows. dataLength: "

    const-string v11, "descriptor not found on characteristic. (desc: "

    const-string v12, "gatt.writeDescriptor() returned "

    const-string v13, ":2902"

    const-string v14, "CCCD descriptor for characteristic not found: "

    const-string v15, "gatt.setCharacteristicNotification("

    const-string v2, "Only supported on devices >= API 26. This device == "

    move-object/from16 v17, v4

    const-string v4, "Only supported on devices >= API 26. This device == "

    move-object/from16 v18, v5

    const-string v5, "onMethodCall: "

    move-object/from16 v20, v3

    const/16 v19, 0x0

    .line 3
    :goto_0
    iget-object v3, v1, LA2/l;->r:Ljava/util/concurrent/Semaphore;

    if-nez v19, :cond_0

    .line 4
    :try_start_0
    invoke-virtual {v3}, Ljava/util/concurrent/Semaphore;->acquire()V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/16 v19, 0x1

    goto :goto_0

    :catchall_0
    move-exception v0

    move-object/from16 v22, v3

    goto/16 :goto_19

    :catch_0
    move-exception v0

    move-object/from16 v22, v3

    goto/16 :goto_18

    :catch_1
    move-object/from16 v22, v3

    .line 5
    :try_start_1
    const-string v3, "failed to acquire mutex, retrying"

    move-object/from16 v23, v6

    const/4 v6, 0x2

    invoke-virtual {v1, v6, v3}, LA2/l;->v(ILjava/lang/String;)V

    move-object/from16 v6, v23

    goto :goto_0

    :cond_0
    move-object/from16 v22, v3

    move-object/from16 v23, v6

    .line 6
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v5, v0, Lh3/m;->a:Ljava/lang/String;

    iget-object v6, v0, Lh3/m;->b:Ljava/lang/Object;

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    move-object/from16 v19, v6

    const/4 v6, 0x5

    invoke-virtual {v1, v6, v3}, LA2/l;->v(ILjava/lang/String;)V

    .line 7
    iget-object v3, v1, LA2/l;->n:Landroid/bluetooth/BluetoothAdapter;

    if-nez v3, :cond_2

    .line 8
    const-string v3, "initializing BluetoothAdapter"

    const/4 v6, 0x5

    invoke-virtual {v1, v6, v3}, LA2/l;->v(ILjava/lang/String;)V

    .line 9
    iget-object v3, v1, LA2/l;->k:Landroid/app/Application;

    const-string v6, "bluetooth"

    invoke-virtual {v3, v6}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroid/bluetooth/BluetoothManager;

    iput-object v3, v1, LA2/l;->m:Landroid/bluetooth/BluetoothManager;

    if-eqz v3, :cond_1

    .line 10
    invoke-virtual {v3}, Landroid/bluetooth/BluetoothManager;->getAdapter()Landroid/bluetooth/BluetoothAdapter;

    move-result-object v3

    goto :goto_1

    :catchall_1
    move-exception v0

    goto/16 :goto_19

    :catch_2
    move-exception v0

    goto/16 :goto_18

    :cond_1
    const/4 v3, 0x0

    :goto_1
    iput-object v3, v1, LA2/l;->n:Landroid/bluetooth/BluetoothAdapter;

    .line 11
    :cond_2
    iget-object v3, v1, LA2/l;->n:Landroid/bluetooth/BluetoothAdapter;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_2
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    const-string v6, "flutterRestart"

    if-nez v3, :cond_3

    .line 12
    :try_start_2
    invoke-virtual {v6, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_3

    const-string v3, "connectedCount"

    .line 13
    invoke-virtual {v3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_3

    const-string v3, "setLogLevel"

    .line 14
    invoke-virtual {v3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_3

    const-string v3, "isSupported"

    .line 15
    invoke-virtual {v3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_3

    const-string v3, "getAdapterName"

    .line 16
    invoke-virtual {v3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_3

    const-string v3, "getAdapterState"

    .line 17
    invoke-virtual {v3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_3

    .line 18
    const-string v0, "bluetoothUnavailable"

    const-string v2, "the device does not support bluetooth"

    move-object/from16 v3, p2

    check-cast v3, LM2/f;

    const/4 v4, 0x0

    invoke-virtual {v3, v0, v2, v4}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 19
    invoke-virtual/range {v22 .. v22}, Ljava/util/concurrent/Semaphore;->release()V

    return-void

    .line 20
    :cond_3
    :try_start_3
    invoke-virtual {v5}, Ljava/lang/String;->hashCode()I

    move-result v3
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_2
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    move/from16 v24, v3

    const-string v3, "readRssi"

    move-object/from16 v25, v7

    const-string v7, "requestConnectionPriority"

    move-object/from16 v26, v8

    const-string v8, "requestMtu"

    move-object/from16 v27, v9

    const-string v9, "setPreferredPhy"

    move-object/from16 v28, v10

    const-string v10, "removeBond"

    const/16 v29, 0x4

    move-object/from16 v30, v11

    const-string v11, "createBond"

    move-object/from16 v31, v12

    const-string v12, "discoverServices"

    move-object/from16 v32, v13

    const-string v13, "clearGattCache"

    move-object/from16 v33, v14

    const-string v14, "readDescriptor"

    move-object/from16 v35, v15

    const-string v15, "readCharacteristic"

    move-object/from16 v36, v2

    const-string v2, "writeDescriptor"

    move-object/from16 v37, v4

    const-string v4, "writeCharacteristic"

    const-string v1, "setNotifyValue"

    sparse-switch v24, :sswitch_data_0

    :cond_4
    move-object/from16 v24, v13

    goto/16 :goto_2

    :sswitch_0
    :try_start_4
    invoke-virtual {v5, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_4

    const/16 v5, 0x1d

    move-object/from16 v24, v13

    goto/16 :goto_3

    :catchall_2
    move-exception v0

    move-object/from16 v1, p0

    goto/16 :goto_19

    :catch_3
    move-exception v0

    move-object/from16 v1, p0

    goto/16 :goto_18

    :sswitch_1
    move-object/from16 v24, v13

    const-string v13, "setOptions"

    invoke-virtual {v5, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_5

    const/4 v5, 0x1

    goto/16 :goto_3

    :sswitch_2
    move-object/from16 v24, v13

    const-string v13, "stopScan"

    invoke-virtual {v5, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_5

    const/16 v5, 0xa

    goto/16 :goto_3

    :sswitch_3
    move-object/from16 v24, v13

    const-string v13, "connectedCount"

    invoke-virtual {v5, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_5

    const/4 v5, 0x2

    goto/16 :goto_3

    :sswitch_4
    move-object/from16 v24, v13

    invoke-virtual {v5, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_5

    const/16 v5, 0xe

    goto/16 :goto_3

    :sswitch_5
    move-object/from16 v24, v13

    invoke-virtual {v5, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_5

    const/16 v5, 0x1b

    goto/16 :goto_3

    :sswitch_6
    move-object/from16 v24, v13

    const-string v13, "isSupported"

    invoke-virtual {v5, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_5

    move/from16 v5, v29

    goto/16 :goto_3

    :sswitch_7
    move-object/from16 v24, v13

    invoke-virtual {v5, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_5

    const/16 v5, 0x1c

    goto/16 :goto_3

    :sswitch_8
    move-object/from16 v24, v13

    const-string v13, "connect"

    invoke-virtual {v5, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_5

    const/16 v5, 0xc

    goto/16 :goto_3

    :sswitch_9
    move-object/from16 v24, v13

    const-string v13, "getBondState"

    invoke-virtual {v5, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_5

    const/16 v5, 0x1a

    goto/16 :goto_3

    :sswitch_a
    move-object/from16 v24, v13

    const-string v13, "disconnect"

    invoke-virtual {v5, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_5

    const/16 v5, 0xd

    goto/16 :goto_3

    :sswitch_b
    move-object/from16 v24, v13

    const-string v13, "getPhySupport"

    invoke-virtual {v5, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_5

    const/16 v5, 0x17

    goto/16 :goto_3

    :sswitch_c
    move-object/from16 v24, v13

    invoke-virtual {v5, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_5

    const/16 v5, 0x11

    goto/16 :goto_3

    :sswitch_d
    move-object/from16 v24, v13

    invoke-virtual {v5, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_5

    const/16 v5, 0x18

    goto/16 :goto_3

    :sswitch_e
    move-object/from16 v24, v13

    invoke-virtual {v5, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_5

    const/16 v5, 0x13

    goto/16 :goto_3

    :sswitch_f
    move-object/from16 v24, v13

    invoke-virtual {v5, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_5

    const/16 v5, 0x14

    goto/16 :goto_3

    :sswitch_10
    move-object/from16 v24, v13

    const-string v13, "getAdapterName"

    invoke-virtual {v5, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_5

    const/4 v5, 0x5

    goto/16 :goto_3

    :sswitch_11
    move-object/from16 v24, v13

    invoke-virtual {v5, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_5

    const/16 v5, 0x16

    goto/16 :goto_3

    :sswitch_12
    move-object/from16 v24, v13

    const-string v13, "setLogLevel"

    invoke-virtual {v5, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_5

    const/4 v5, 0x3

    goto/16 :goto_3

    :sswitch_13
    move-object/from16 v24, v13

    const-string v13, "turnOn"

    invoke-virtual {v5, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_5

    const/4 v5, 0x7

    goto/16 :goto_3

    :sswitch_14
    move-object/from16 v24, v13

    invoke-virtual {v5, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_5

    const/16 v5, 0x15

    goto/16 :goto_3

    :sswitch_15
    move-object/from16 v24, v13

    invoke-virtual {v5, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_5

    const/16 v5, 0xf

    goto/16 :goto_3

    :sswitch_16
    move-object/from16 v24, v13

    const-string v13, "turnOff"

    invoke-virtual {v5, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_5

    const/16 v5, 0x8

    goto :goto_3

    :sswitch_17
    move-object/from16 v24, v13

    invoke-virtual {v5, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_5

    const/16 v5, 0x10

    goto :goto_3

    :sswitch_18
    move-object/from16 v24, v13

    invoke-virtual {v5, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_5

    const/16 v5, 0x12

    goto :goto_3

    :sswitch_19
    move-object/from16 v24, v13

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_5

    const/4 v5, 0x0

    goto :goto_3

    :sswitch_1a
    move-object/from16 v24, v13

    const-string v13, "getBondedDevices"

    invoke-virtual {v5, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_5

    const/16 v5, 0x19

    goto :goto_3

    :sswitch_1b
    move-object/from16 v24, v13

    const-string v13, "getAdapterState"

    invoke-virtual {v5, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_5

    const/4 v5, 0x6

    goto :goto_3

    :sswitch_1c
    move-object/from16 v24, v13

    const-string v13, "getSystemDevices"

    invoke-virtual {v5, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_5

    const/16 v5, 0xb

    goto :goto_3

    :sswitch_1d
    move-object/from16 v24, v13

    const-string v13, "startScan"

    invoke-virtual {v5, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_3
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    if-eqz v5, :cond_5

    const/16 v5, 0x9

    goto :goto_3

    :cond_5
    :goto_2
    const/4 v5, -0x1

    :goto_3
    const-string v13, " : "

    move/from16 v38, v5

    const-string v39, ""

    const-string v5, "instance_id"

    move-object/from16 v40, v6

    const-string v6, "characteristic_uuid"

    move-object/from16 v41, v12

    const-string v12, "service_uuid"

    move-object/from16 v42, v15

    const-string v15, "primary_service_uuid"

    move-object/from16 v43, v4

    const-string v4, "android.permission.BLUETOOTH_CONNECT"

    move-object/from16 v44, v4

    const-string v4, "remote_id"

    move-object/from16 v45, v14

    const-string v14, "device is disconnected"

    move-object/from16 v46, v2

    const-string v2, ":"

    move-object/from16 v48, v2

    move-object/from16 v47, v13

    move-object/from16 v13, p0

    iget-object v2, v13, LA2/l;->s:Ljava/util/concurrent/ConcurrentHashMap;

    packed-switch v38, :pswitch_data_0

    .line 21
    :try_start_5
    move-object/from16 v0, p2

    check-cast v0, LM2/f;

    invoke-virtual {v0}, LM2/f;->a()V

    :goto_4
    move-object v1, v13

    goto/16 :goto_17

    :goto_5
    move-object v1, v13

    goto/16 :goto_19

    :goto_6
    move-object v1, v13

    goto/16 :goto_18

    .line 22
    :pswitch_0
    move-object/from16 v6, v19

    check-cast v6, Ljava/lang/String;

    .line 23
    invoke-virtual {v2, v6}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/bluetooth/BluetoothGatt;

    if-nez v0, :cond_6

    .line 24
    move-object/from16 v0, p2

    check-cast v0, LM2/f;

    move-object/from16 v1, v24

    const/4 v4, 0x0

    invoke-virtual {v0, v1, v14, v4}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    goto :goto_4

    :cond_6
    move-object/from16 v1, v24

    .line 25
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v2

    const-string v3, "refresh"

    const/4 v4, 0x0

    invoke-virtual {v2, v3, v4}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v2

    if-nez v2, :cond_7

    .line 26
    const-string v0, "unsupported on this android version"

    move-object/from16 v2, p2

    check-cast v2, LM2/f;

    invoke-virtual {v2, v1, v0, v4}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    goto :goto_4

    :catchall_3
    move-exception v0

    goto :goto_5

    :catch_4
    move-exception v0

    goto :goto_6

    .line 27
    :cond_7
    invoke-virtual {v2, v0, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    move-object/from16 v1, p2

    check-cast v1, LM2/f;

    invoke-virtual {v1, v0}, LM2/f;->c(Ljava/lang/Object;)V

    goto :goto_4

    .line 29
    :pswitch_1
    move-object/from16 v6, v19

    check-cast v6, Ljava/lang/String;

    .line 30
    iget-object v0, v13, LA2/l;->n:Landroid/bluetooth/BluetoothAdapter;

    invoke-virtual {v0, v6}, Landroid/bluetooth/BluetoothAdapter;->getRemoteDevice(Ljava/lang/String;)Landroid/bluetooth/BluetoothDevice;

    move-result-object v0

    .line 31
    invoke-virtual {v0}, Landroid/bluetooth/BluetoothDevice;->getBondState()I

    move-result v1

    const/16 v2, 0xa

    if-ne v1, v2, :cond_8

    .line 32
    const-string v0, "already not bonded"

    const/4 v1, 0x3

    invoke-virtual {v13, v1, v0}, LA2/l;->v(ILjava/lang/String;)V

    .line 33
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    move-object/from16 v1, p2

    check-cast v1, LM2/f;

    invoke-virtual {v1, v0}, LM2/f;->c(Ljava/lang/Object;)V

    goto :goto_4

    .line 34
    :cond_8
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    const/4 v4, 0x0

    invoke-virtual {v1, v10, v4}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v1

    .line 35
    invoke-virtual {v1, v0, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_9

    .line 36
    const-string v0, "device.removeBond() returned false"

    move-object/from16 v1, p2

    check-cast v1, LM2/f;

    invoke-virtual {v1, v10, v0, v4}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    goto/16 :goto_4

    .line 37
    :cond_9
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    move-object/from16 v1, p2

    check-cast v1, LM2/f;

    invoke-virtual {v1, v0}, LM2/f;->c(Ljava/lang/Object;)V

    goto/16 :goto_4

    .line 38
    :pswitch_2
    invoke-virtual {v0}, Lh3/m;->b()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/HashMap;

    .line 39
    invoke-virtual {v0, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    .line 40
    const-string v3, "pin"

    invoke-virtual {v0, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    if-eqz v3, :cond_a

    .line 41
    iget-object v3, v13, LA2/l;->v:Ljava/util/concurrent/ConcurrentHashMap;

    const-string v4, "pin"

    invoke-virtual {v0, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [B

    invoke-virtual {v3, v1, v0}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 42
    :cond_a
    invoke-virtual {v2, v1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/bluetooth/BluetoothGatt;

    if-nez v0, :cond_b

    .line 43
    move-object/from16 v0, p2

    check-cast v0, LM2/f;

    const/4 v4, 0x0

    invoke-virtual {v0, v11, v14, v4}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    goto/16 :goto_4

    .line 44
    :cond_b
    iget-object v0, v13, LA2/l;->n:Landroid/bluetooth/BluetoothAdapter;

    invoke-virtual {v0, v1}, Landroid/bluetooth/BluetoothAdapter;->getRemoteDevice(Ljava/lang/String;)Landroid/bluetooth/BluetoothDevice;

    move-result-object v0

    .line 45
    invoke-virtual {v0}, Landroid/bluetooth/BluetoothDevice;->getBondState()I

    move-result v1

    const/16 v2, 0xc

    if-ne v1, v2, :cond_c

    .line 46
    const-string v0, "already bonded"

    const/4 v1, 0x3

    invoke-virtual {v13, v1, v0}, LA2/l;->v(ILjava/lang/String;)V

    .line 47
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    move-object/from16 v1, p2

    check-cast v1, LM2/f;

    invoke-virtual {v1, v0}, LM2/f;->c(Ljava/lang/Object;)V

    goto/16 :goto_4

    .line 48
    :cond_c
    invoke-virtual {v0}, Landroid/bluetooth/BluetoothDevice;->getBondState()I

    move-result v1

    const/16 v2, 0xb

    if-ne v1, v2, :cond_d

    .line 49
    const-string v0, "bonding already in progress"

    const/4 v1, 0x3

    invoke-virtual {v13, v1, v0}, LA2/l;->v(ILjava/lang/String;)V

    .line 50
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    move-object/from16 v1, p2

    check-cast v1, LM2/f;

    invoke-virtual {v1, v0}, LM2/f;->c(Ljava/lang/Object;)V

    goto/16 :goto_4

    .line 51
    :cond_d
    invoke-virtual {v0}, Landroid/bluetooth/BluetoothDevice;->createBond()Z

    move-result v0

    if-nez v0, :cond_e

    .line 52
    const-string v0, "device.createBond() returned false"

    move-object/from16 v1, p2

    check-cast v1, LM2/f;

    const/4 v4, 0x0

    invoke-virtual {v1, v11, v0, v4}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    goto/16 :goto_4

    .line 53
    :cond_e
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    move-object/from16 v1, p2

    check-cast v1, LM2/f;

    invoke-virtual {v1, v0}, LM2/f;->c(Ljava/lang/Object;)V

    goto/16 :goto_4

    .line 54
    :pswitch_3
    move-object/from16 v6, v19

    check-cast v6, Ljava/lang/String;

    .line 55
    iget-object v0, v13, LA2/l;->n:Landroid/bluetooth/BluetoothAdapter;

    invoke-virtual {v0, v6}, Landroid/bluetooth/BluetoothAdapter;->getRemoteDevice(Ljava/lang/String;)Landroid/bluetooth/BluetoothDevice;

    move-result-object v0

    .line 56
    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 57
    invoke-virtual {v1, v4, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 58
    const-string v2, "bond_state"

    invoke-virtual {v0}, Landroid/bluetooth/BluetoothDevice;->getBondState()I

    move-result v0

    const/16 v3, 0xb

    if-eq v0, v3, :cond_10

    const/16 v3, 0xc

    if-eq v0, v3, :cond_f

    const/16 v16, 0x0

    goto :goto_7

    :cond_f
    const/16 v16, 0x2

    goto :goto_7

    :cond_10
    const/16 v16, 0x1

    :goto_7
    invoke-static/range {v16 .. v16}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v1, v2, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 59
    const-string v0, "prev_state"

    const/4 v4, 0x0

    invoke-virtual {v1, v0, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 60
    move-object/from16 v0, p2

    check-cast v0, LM2/f;

    invoke-virtual {v0, v1}, LM2/f;->c(Ljava/lang/Object;)V

    goto/16 :goto_4

    .line 61
    :pswitch_4
    iget-object v0, v13, LA2/l;->n:Landroid/bluetooth/BluetoothAdapter;

    invoke-virtual {v0}, Landroid/bluetooth/BluetoothAdapter;->getBondedDevices()Ljava/util/Set;

    move-result-object v0

    .line 62
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 63
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_8
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_11

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/bluetooth/BluetoothDevice;

    .line 64
    invoke-static {v2}, LA2/l;->h(Landroid/bluetooth/BluetoothDevice;)Ljava/util/HashMap;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_8

    .line 65
    :cond_11
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 66
    const-string v2, "devices"

    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 67
    move-object/from16 v1, p2

    check-cast v1, LM2/f;

    invoke-virtual {v1, v0}, LM2/f;->c(Ljava/lang/Object;)V

    goto/16 :goto_4

    .line 68
    :pswitch_5
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v3, 0x1a

    if-ge v1, v3, :cond_12

    .line 69
    new-instance v0, Ljava/lang/StringBuilder;

    move-object/from16 v2, v37

    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    move-object/from16 v1, p2

    check-cast v1, LM2/f;

    const/4 v4, 0x0

    invoke-virtual {v1, v9, v0, v4}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    goto/16 :goto_4

    .line 70
    :cond_12
    invoke-virtual {v0}, Lh3/m;->b()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/HashMap;

    .line 71
    invoke-virtual {v0, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    .line 72
    const-string v3, "tx_phy"

    invoke-virtual {v0, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Integer;

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    .line 73
    const-string v4, "rx_phy"

    invoke-virtual {v0, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Integer;

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    .line 74
    const-string v5, "phy_options"

    invoke-virtual {v0, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    .line 75
    invoke-virtual {v2, v1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/bluetooth/BluetoothGatt;

    if-nez v1, :cond_13

    .line 76
    move-object/from16 v0, p2

    check-cast v0, LM2/f;

    const/4 v4, 0x0

    invoke-virtual {v0, v9, v14, v4}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    goto/16 :goto_4

    .line 77
    :cond_13
    invoke-static {v1, v3, v4, v0}, LA2/a;->m(Landroid/bluetooth/BluetoothGatt;III)V

    .line 78
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    move-object/from16 v1, p2

    check-cast v1, LM2/f;

    invoke-virtual {v1, v0}, LM2/f;->c(Ljava/lang/Object;)V

    goto/16 :goto_4

    .line 79
    :pswitch_6
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v3, 0x1a

    if-ge v0, v3, :cond_14

    .line 80
    const-string v1, "getPhySupport"

    new-instance v2, Ljava/lang/StringBuilder;

    move-object/from16 v3, v36

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    move-object/from16 v2, p2

    check-cast v2, LM2/f;

    const/4 v4, 0x0

    invoke-virtual {v2, v1, v0, v4}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    goto/16 :goto_4

    .line 81
    :cond_14
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 82
    const-string v1, "le_2M"

    iget-object v2, v13, LA2/l;->n:Landroid/bluetooth/BluetoothAdapter;

    invoke-static {v2}, LA2/a;->z(Landroid/bluetooth/BluetoothAdapter;)Z

    move-result v2

    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 83
    const-string v1, "le_coded"

    iget-object v2, v13, LA2/l;->n:Landroid/bluetooth/BluetoothAdapter;

    invoke-static {v2}, LA2/a;->t(Landroid/bluetooth/BluetoothAdapter;)Z

    move-result v2

    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 84
    move-object/from16 v1, p2

    check-cast v1, LM2/f;

    invoke-virtual {v1, v0}, LM2/f;->c(Ljava/lang/Object;)V

    goto/16 :goto_4

    .line 85
    :pswitch_7
    invoke-virtual {v0}, Lh3/m;->b()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/HashMap;

    .line 86
    invoke-virtual {v0, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    .line 87
    const-string v3, "connection_priority"

    invoke-virtual {v0, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    .line 88
    invoke-virtual {v2, v1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/bluetooth/BluetoothGatt;

    if-nez v1, :cond_15

    .line 89
    move-object/from16 v0, p2

    check-cast v0, LM2/f;

    const/4 v4, 0x0

    invoke-virtual {v0, v7, v14, v4}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    goto/16 :goto_4

    .line 90
    :cond_15
    invoke-static {v0}, LA2/l;->j(I)I

    move-result v0

    .line 91
    invoke-virtual {v1, v0}, Landroid/bluetooth/BluetoothGatt;->requestConnectionPriority(I)Z

    move-result v0

    if-nez v0, :cond_16

    .line 92
    const-string v0, "gatt.requestConnectionPriority() returned false"

    move-object/from16 v1, p2

    check-cast v1, LM2/f;

    const/4 v4, 0x0

    invoke-virtual {v1, v7, v0, v4}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    goto/16 :goto_4

    .line 93
    :cond_16
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    move-object/from16 v1, p2

    check-cast v1, LM2/f;

    invoke-virtual {v1, v0}, LM2/f;->c(Ljava/lang/Object;)V

    goto/16 :goto_4

    .line 94
    :pswitch_8
    move-object/from16 v6, v19

    check-cast v6, Ljava/lang/String;

    .line 95
    invoke-virtual {v2, v6}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/bluetooth/BluetoothGatt;

    if-nez v0, :cond_17

    .line 96
    move-object/from16 v0, p2

    check-cast v0, LM2/f;

    const/4 v4, 0x0

    invoke-virtual {v0, v3, v14, v4}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    goto/16 :goto_4

    .line 97
    :cond_17
    invoke-virtual {v0}, Landroid/bluetooth/BluetoothGatt;->readRemoteRssi()Z

    move-result v0

    if-nez v0, :cond_18

    .line 98
    const-string v0, "gatt.readRemoteRssi() returned false"

    move-object/from16 v1, p2

    check-cast v1, LM2/f;

    const/4 v4, 0x0

    invoke-virtual {v1, v3, v0, v4}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    goto/16 :goto_4

    .line 99
    :cond_18
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    move-object/from16 v1, p2

    check-cast v1, LM2/f;

    invoke-virtual {v1, v0}, LM2/f;->c(Ljava/lang/Object;)V

    goto/16 :goto_4

    .line 100
    :pswitch_9
    invoke-virtual {v0}, Lh3/m;->b()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/HashMap;

    .line 101
    invoke-virtual {v0, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    .line 102
    const-string v3, "mtu"

    invoke-virtual {v0, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    .line 103
    invoke-virtual {v2, v1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/bluetooth/BluetoothGatt;

    if-nez v1, :cond_19

    .line 104
    move-object/from16 v0, p2

    check-cast v0, LM2/f;

    const/4 v4, 0x0

    invoke-virtual {v0, v8, v14, v4}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    goto/16 :goto_4

    .line 105
    :cond_19
    invoke-virtual {v1, v0}, Landroid/bluetooth/BluetoothGatt;->requestMtu(I)Z

    move-result v0

    if-nez v0, :cond_1a

    .line 106
    const-string v0, "gatt.requestMtu() returned false"

    move-object/from16 v1, p2

    check-cast v1, LM2/f;

    const/4 v4, 0x0

    invoke-virtual {v1, v8, v0, v4}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    goto/16 :goto_4

    .line 107
    :cond_1a
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    move-object/from16 v1, p2

    check-cast v1, LM2/f;

    invoke-virtual {v1, v0}, LM2/f;->c(Ljava/lang/Object;)V

    goto/16 :goto_4

    .line 108
    :pswitch_a
    invoke-virtual {v0}, Lh3/m;->b()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/HashMap;

    .line 109
    invoke-virtual {v0, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    .line 110
    invoke-virtual {v0, v15}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    .line 111
    invoke-virtual {v0, v12}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    .line 112
    invoke-virtual {v0, v6}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    .line 113
    invoke-virtual {v0, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Integer;

    .line 114
    const-string v8, "force_indications"

    invoke-virtual {v0, v8}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Boolean;

    invoke-virtual {v8}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v8

    .line 115
    const-string v9, "enable"

    invoke-virtual {v0, v9}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    .line 116
    invoke-virtual {v2, v3}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/bluetooth/BluetoothGatt;

    if-nez v2, :cond_1b

    .line 117
    move-object/from16 v0, p2

    check-cast v0, LM2/f;

    const/4 v4, 0x0

    invoke-virtual {v0, v1, v14, v4}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    goto/16 :goto_4

    .line 118
    :cond_1b
    invoke-static {v2, v4, v7, v6, v5}, LA2/l;->u(Landroid/bluetooth/BluetoothGatt;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)LT2/d;

    move-result-object v9

    .line 119
    iget-object v10, v9, LT2/d;->m:Ljava/lang/Object;

    check-cast v10, Ljava/lang/String;

    if-eqz v10, :cond_1c

    .line 120
    move-object/from16 v0, p2

    check-cast v0, LM2/f;

    const/4 v4, 0x0

    invoke-virtual {v0, v1, v10, v4}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    goto/16 :goto_4

    .line 121
    :cond_1c
    iget-object v9, v9, LT2/d;->l:Ljava/lang/Object;

    check-cast v9, Landroid/bluetooth/BluetoothGattCharacteristic;

    .line 122
    invoke-virtual {v2, v9, v0}, Landroid/bluetooth/BluetoothGatt;->setCharacteristicNotification(Landroid/bluetooth/BluetoothGattCharacteristic;Z)Z

    move-result v10

    if-nez v10, :cond_1d

    .line 123
    new-instance v2, Ljava/lang/StringBuilder;

    move-object/from16 v3, v35

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v0, ") returned false"

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    move-object/from16 v2, p2

    check-cast v2, LM2/f;

    const/4 v4, 0x0

    invoke-virtual {v2, v1, v0, v4}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    goto/16 :goto_4

    .line 124
    :cond_1d
    const-string v10, "2902"

    invoke-virtual {v9}, Landroid/bluetooth/BluetoothGattCharacteristic;->getDescriptors()Ljava/util/List;

    move-result-object v11

    invoke-static {v10, v11}, LA2/l;->m(Ljava/lang/String;Ljava/util/List;)Landroid/bluetooth/BluetoothGattDescriptor;

    move-result-object v10

    if-nez v10, :cond_1e

    .line 125
    invoke-virtual {v9}, Landroid/bluetooth/BluetoothGattCharacteristic;->getUuid()Ljava/util/UUID;

    move-result-object v0

    invoke-static {v0}, LA2/l;->x(Ljava/util/UUID;)Ljava/lang/String;

    move-result-object v0

    .line 126
    new-instance v1, Ljava/lang/StringBuilder;

    move-object/from16 v2, v33

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x3

    invoke-virtual {v13, v1, v0}, LA2/l;->v(ILjava/lang/String;)V

    .line 127
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    move-object/from16 v1, p2

    check-cast v1, LM2/f;

    invoke-virtual {v1, v0}, LM2/f;->c(Ljava/lang/Object;)V
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_4
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 128
    invoke-virtual/range {v22 .. v22}, Ljava/util/concurrent/Semaphore;->release()V

    return-void

    :cond_1e
    if-eqz v0, :cond_25

    .line 129
    :try_start_6
    invoke-virtual {v9}, Landroid/bluetooth/BluetoothGattCharacteristic;->getProperties()I

    move-result v0

    and-int/lit8 v0, v0, 0x10

    if-lez v0, :cond_1f

    const/4 v0, 0x1

    goto :goto_9

    :cond_1f
    const/4 v0, 0x0

    .line 130
    :goto_9
    invoke-virtual {v9}, Landroid/bluetooth/BluetoothGattCharacteristic;->getProperties()I

    move-result v9

    and-int/lit8 v9, v9, 0x20

    if-lez v9, :cond_20

    const/16 v16, 0x1

    goto :goto_a

    :cond_20
    const/16 v16, 0x0

    :goto_a
    if-nez v16, :cond_21

    if-nez v0, :cond_21

    .line 131
    const-string v0, "neither NOTIFY nor INDICATE properties are supported by this BLE characteristic"

    move-object/from16 v2, p2

    check-cast v2, LM2/f;

    const/4 v4, 0x0

    invoke-virtual {v2, v1, v0, v4}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    goto/16 :goto_4

    :cond_21
    if-eqz v8, :cond_22

    if-nez v16, :cond_22

    .line 132
    const-string v0, "INDICATE not supported by this BLE characteristic"

    move-object/from16 v2, p2

    check-cast v2, LM2/f;

    const/4 v4, 0x0

    invoke-virtual {v2, v1, v0, v4}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    goto/16 :goto_4

    :cond_22
    if-eqz v16, :cond_23

    .line 133
    sget-object v9, Landroid/bluetooth/BluetoothGattDescriptor;->ENABLE_INDICATION_VALUE:[B

    goto :goto_b

    :cond_23
    const/4 v9, 0x0

    :goto_b
    if-eqz v0, :cond_24

    .line 134
    sget-object v9, Landroid/bluetooth/BluetoothGattDescriptor;->ENABLE_NOTIFICATION_VALUE:[B

    :cond_24
    if-eqz v8, :cond_26

    .line 135
    sget-object v9, Landroid/bluetooth/BluetoothGattDescriptor;->ENABLE_INDICATION_VALUE:[B

    goto :goto_c

    .line 136
    :cond_25
    sget-object v9, Landroid/bluetooth/BluetoothGattDescriptor;->DISABLE_NOTIFICATION_VALUE:[B

    :cond_26
    :goto_c
    if-nez v4, :cond_27

    move-object/from16 v4, v39

    .line 137
    :cond_27
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-object/from16 v3, v48

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-object/from16 v3, v32

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 138
    iget-object v3, v13, LA2/l;->z:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v3, v0, v9}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 139
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v3, 0x21

    if-lt v0, v3, :cond_28

    .line 140
    invoke-static {v2, v10, v9}, LA2/b;->c(Landroid/bluetooth/BluetoothGatt;Landroid/bluetooth/BluetoothGattDescriptor;[B)I

    move-result v0

    if-eqz v0, :cond_2a

    .line 141
    new-instance v2, Ljava/lang/StringBuilder;

    move-object/from16 v3, v31

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-object/from16 v7, v47

    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {v0}, LA2/l;->g(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 142
    move-object/from16 v2, p2

    check-cast v2, LM2/f;

    const/4 v4, 0x0

    invoke-virtual {v2, v1, v0, v4}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    goto/16 :goto_4

    .line 143
    :cond_28
    invoke-virtual {v10, v9}, Landroid/bluetooth/BluetoothGattDescriptor;->setValue([B)Z

    move-result v0

    if-nez v0, :cond_29

    .line 144
    const-string v0, "cccd.setValue() returned false"

    move-object/from16 v2, p2

    check-cast v2, LM2/f;

    const/4 v4, 0x0

    invoke-virtual {v2, v1, v0, v4}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    goto/16 :goto_4

    .line 145
    :cond_29
    invoke-virtual {v2, v10}, Landroid/bluetooth/BluetoothGatt;->writeDescriptor(Landroid/bluetooth/BluetoothGattDescriptor;)Z

    move-result v0

    if-nez v0, :cond_2a

    .line 146
    const-string v0, "gatt.writeDescriptor() returned false"

    move-object/from16 v2, p2

    check-cast v2, LM2/f;

    const/4 v4, 0x0

    invoke-virtual {v2, v1, v0, v4}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    goto/16 :goto_4

    .line 147
    :cond_2a
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    move-object/from16 v1, p2

    check-cast v1, LM2/f;

    invoke-virtual {v1, v0}, LM2/f;->c(Ljava/lang/Object;)V

    goto/16 :goto_4

    :pswitch_b
    move-object/from16 v7, v47

    move-object/from16 v3, v48

    .line 148
    invoke-virtual {v0}, Lh3/m;->b()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/HashMap;

    .line 149
    invoke-virtual {v0, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    .line 150
    invoke-virtual {v0, v15}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    .line 151
    invoke-virtual {v0, v12}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/String;

    .line 152
    invoke-virtual {v0, v6}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    .line 153
    invoke-virtual {v0, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Integer;

    .line 154
    const-string v9, "descriptor_uuid"

    invoke-virtual {v0, v9}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/String;

    .line 155
    const-string v10, "value"

    invoke-virtual {v0, v10}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [B

    .line 156
    invoke-virtual {v2, v1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/bluetooth/BluetoothGatt;

    if-nez v2, :cond_2b

    .line 157
    move-object/from16 v0, p2

    check-cast v0, LM2/f;

    move-object/from16 v10, v46

    const/4 v4, 0x0

    invoke-virtual {v0, v10, v14, v4}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    goto/16 :goto_4

    :cond_2b
    move-object/from16 v10, v46

    .line 158
    invoke-static {v2, v4, v8, v6, v5}, LA2/l;->u(Landroid/bluetooth/BluetoothGatt;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)LT2/d;

    move-result-object v11

    .line 159
    iget-object v12, v11, LT2/d;->m:Ljava/lang/Object;

    check-cast v12, Ljava/lang/String;

    if-eqz v12, :cond_2c

    .line 160
    move-object/from16 v0, p2

    check-cast v0, LM2/f;

    const/4 v4, 0x0

    invoke-virtual {v0, v10, v12, v4}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    goto/16 :goto_4

    .line 161
    :cond_2c
    iget-object v11, v11, LT2/d;->l:Ljava/lang/Object;

    check-cast v11, Landroid/bluetooth/BluetoothGattCharacteristic;

    .line 162
    invoke-virtual {v11}, Landroid/bluetooth/BluetoothGattCharacteristic;->getDescriptors()Ljava/util/List;

    move-result-object v11

    invoke-static {v9, v11}, LA2/l;->m(Ljava/lang/String;Ljava/util/List;)Landroid/bluetooth/BluetoothGattDescriptor;

    move-result-object v11

    if-nez v11, :cond_2d

    .line 163
    new-instance v0, Ljava/lang/StringBuilder;

    move-object/from16 v1, v30

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " chr: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ")"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 164
    move-object/from16 v1, p2

    check-cast v1, LM2/f;

    const/4 v4, 0x0

    invoke-virtual {v1, v10, v0, v4}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    goto/16 :goto_4

    .line 165
    :cond_2d
    iget-object v12, v13, LA2/l;->w:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v12, v1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/lang/Integer;

    invoke-virtual {v12}, Ljava/lang/Integer;->intValue()I

    move-result v12

    const/16 v34, 0x3

    add-int/lit8 v12, v12, -0x3

    .line 166
    array-length v14, v0

    if-ge v12, v14, :cond_2e

    .line 167
    new-instance v1, Ljava/lang/StringBuilder;

    move-object/from16 v2, v28

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    array-length v0, v0

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, "> max: "

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v12}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 168
    move-object/from16 v1, p2

    check-cast v1, LM2/f;

    const/4 v4, 0x0

    invoke-virtual {v1, v10, v0, v4}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    goto/16 :goto_4

    :cond_2e
    if-nez v4, :cond_2f

    move-object/from16 v4, v39

    .line 169
    :cond_2f
    new-instance v12, Ljava/lang/StringBuilder;

    invoke-direct {v12}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v12, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v12, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    .line 170
    iget-object v3, v13, LA2/l;->z:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v3, v1, v0}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 171
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v3, 0x21

    if-lt v1, v3, :cond_30

    .line 172
    invoke-static {v2, v11, v0}, LA2/b;->c(Landroid/bluetooth/BluetoothGatt;Landroid/bluetooth/BluetoothGattDescriptor;[B)I

    move-result v0

    if-eqz v0, :cond_32

    .line 173
    new-instance v1, Ljava/lang/StringBuilder;

    move-object/from16 v2, v27

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {v0}, LA2/l;->g(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 174
    move-object/from16 v1, p2

    check-cast v1, LM2/f;

    const/4 v4, 0x0

    invoke-virtual {v1, v10, v0, v4}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_4
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 175
    invoke-virtual/range {v22 .. v22}, Ljava/util/concurrent/Semaphore;->release()V

    return-void

    .line 176
    :cond_30
    :try_start_7
    invoke-virtual {v11, v0}, Landroid/bluetooth/BluetoothGattDescriptor;->setValue([B)Z

    move-result v0

    if-nez v0, :cond_31

    .line 177
    const-string v0, "descriptor.setValue() returned false"

    move-object/from16 v1, p2

    check-cast v1, LM2/f;

    const/4 v4, 0x0

    invoke-virtual {v1, v10, v0, v4}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    goto/16 :goto_4

    .line 178
    :cond_31
    invoke-virtual {v2, v11}, Landroid/bluetooth/BluetoothGatt;->writeDescriptor(Landroid/bluetooth/BluetoothGattDescriptor;)Z

    move-result v0

    if-nez v0, :cond_32

    .line 179
    const-string v0, "gatt.writeDescriptor() returned false"

    move-object/from16 v1, p2

    check-cast v1, LM2/f;

    const/4 v4, 0x0

    invoke-virtual {v1, v10, v0, v4}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    goto/16 :goto_4

    .line 180
    :cond_32
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    move-object/from16 v1, p2

    check-cast v1, LM2/f;

    invoke-virtual {v1, v0}, LM2/f;->c(Ljava/lang/Object;)V

    goto/16 :goto_4

    :pswitch_c
    move-object/from16 v10, v46

    .line 181
    invoke-virtual {v0}, Lh3/m;->b()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/HashMap;

    .line 182
    invoke-virtual {v0, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    .line 183
    invoke-virtual {v0, v15}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    .line 184
    invoke-virtual {v0, v12}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    .line 185
    invoke-virtual {v0, v6}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    .line 186
    invoke-virtual {v0, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Integer;

    .line 187
    const-string v7, "descriptor_uuid"

    invoke-virtual {v0, v7}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    .line 188
    invoke-virtual {v2, v1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/bluetooth/BluetoothGatt;

    if-nez v1, :cond_33

    .line 189
    move-object/from16 v0, p2

    check-cast v0, LM2/f;

    move-object/from16 v2, v45

    const/4 v4, 0x0

    invoke-virtual {v0, v2, v14, v4}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    goto/16 :goto_4

    :cond_33
    move-object/from16 v2, v45

    .line 190
    invoke-static {v1, v3, v4, v6, v5}, LA2/l;->u(Landroid/bluetooth/BluetoothGatt;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)LT2/d;

    move-result-object v3

    .line 191
    iget-object v4, v3, LT2/d;->m:Ljava/lang/Object;

    check-cast v4, Ljava/lang/String;

    if-eqz v4, :cond_34

    .line 192
    move-object/from16 v0, p2

    check-cast v0, LM2/f;

    const/4 v1, 0x0

    invoke-virtual {v0, v2, v4, v1}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    goto/16 :goto_4

    .line 193
    :cond_34
    iget-object v3, v3, LT2/d;->l:Ljava/lang/Object;

    check-cast v3, Landroid/bluetooth/BluetoothGattCharacteristic;

    .line 194
    invoke-virtual {v3}, Landroid/bluetooth/BluetoothGattCharacteristic;->getDescriptors()Ljava/util/List;

    move-result-object v3

    invoke-static {v0, v3}, LA2/l;->m(Ljava/lang/String;Ljava/util/List;)Landroid/bluetooth/BluetoothGattDescriptor;

    move-result-object v3

    if-nez v3, :cond_35

    .line 195
    new-instance v1, Ljava/lang/StringBuilder;

    move-object/from16 v2, v26

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, " chr: "

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, ")"

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 196
    move-object/from16 v1, p2

    check-cast v1, LM2/f;

    const/4 v4, 0x0

    invoke-virtual {v1, v10, v0, v4}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    goto/16 :goto_4

    .line 197
    :cond_35
    invoke-virtual {v1, v3}, Landroid/bluetooth/BluetoothGatt;->readDescriptor(Landroid/bluetooth/BluetoothGattDescriptor;)Z

    move-result v0

    if-nez v0, :cond_36

    .line 198
    const-string v0, "gatt.readDescriptor() returned false"

    move-object/from16 v1, p2

    check-cast v1, LM2/f;

    const/4 v4, 0x0

    invoke-virtual {v1, v2, v0, v4}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    goto/16 :goto_4

    .line 199
    :cond_36
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    move-object/from16 v1, p2

    check-cast v1, LM2/f;

    invoke-virtual {v1, v0}, LM2/f;->c(Ljava/lang/Object;)V

    goto/16 :goto_4

    :pswitch_d
    move-object/from16 v7, v47

    move-object/from16 v3, v48

    .line 200
    invoke-virtual {v0}, Lh3/m;->b()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/HashMap;

    .line 201
    invoke-virtual {v0, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    .line 202
    invoke-virtual {v0, v15}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    .line 203
    invoke-virtual {v0, v12}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/String;

    .line 204
    invoke-virtual {v0, v6}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    .line 205
    invoke-virtual {v0, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Integer;

    .line 206
    const-string v9, "value"

    invoke-virtual {v0, v9}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, [B

    .line 207
    const-string v10, "write_type"

    invoke-virtual {v0, v10}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/lang/Integer;

    invoke-virtual {v10}, Ljava/lang/Integer;->intValue()I

    move-result v10

    .line 208
    const-string v11, "allow_long_write"

    invoke-virtual {v0, v11}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-eqz v0, :cond_37

    const/4 v0, 0x1

    goto :goto_d

    :cond_37
    const/4 v0, 0x0

    :goto_d
    if-nez v10, :cond_38

    const/4 v11, 0x2

    goto :goto_e

    :cond_38
    const/4 v11, 0x1

    .line 209
    :goto_e
    invoke-virtual {v2, v1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/bluetooth/BluetoothGatt;

    if-nez v2, :cond_39

    .line 210
    move-object/from16 v0, p2

    check-cast v0, LM2/f;

    move-object/from16 v12, v43

    const/4 v4, 0x0

    invoke-virtual {v0, v12, v14, v4}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    goto/16 :goto_4

    :cond_39
    move-object/from16 v12, v43

    .line 211
    invoke-static {v2, v4, v8, v6, v5}, LA2/l;->u(Landroid/bluetooth/BluetoothGatt;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)LT2/d;

    move-result-object v14

    .line 212
    iget-object v15, v14, LT2/d;->m:Ljava/lang/Object;

    check-cast v15, Ljava/lang/String;

    if-eqz v15, :cond_3a

    .line 213
    move-object/from16 v0, p2

    check-cast v0, LM2/f;

    const/4 v4, 0x0

    invoke-virtual {v0, v12, v15, v4}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    goto/16 :goto_4

    .line 214
    :cond_3a
    iget-object v14, v14, LT2/d;->l:Ljava/lang/Object;

    check-cast v14, Landroid/bluetooth/BluetoothGattCharacteristic;

    const/4 v15, 0x1

    if-ne v11, v15, :cond_3b

    .line 215
    invoke-virtual {v14}, Landroid/bluetooth/BluetoothGattCharacteristic;->getProperties()I

    move-result v15

    and-int/lit8 v15, v15, 0x4

    if-nez v15, :cond_3c

    .line 216
    const-string v0, "The WRITE_NO_RESPONSE property is not supported by this BLE characteristic"

    move-object/from16 v1, p2

    check-cast v1, LM2/f;

    const/4 v4, 0x0

    invoke-virtual {v1, v12, v0, v4}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    goto/16 :goto_4

    .line 217
    :cond_3b
    invoke-virtual {v14}, Landroid/bluetooth/BluetoothGattCharacteristic;->getProperties()I

    move-result v15

    and-int/lit8 v15, v15, 0x8

    if-nez v15, :cond_3c

    .line 218
    const-string v0, "The WRITE property is not supported by this BLE characteristic"

    move-object/from16 v1, p2

    check-cast v1, LM2/f;

    const/4 v4, 0x0

    invoke-virtual {v1, v12, v0, v4}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    goto/16 :goto_4

    .line 219
    :cond_3c
    invoke-virtual {v13, v11, v1, v0}, LA2/l;->o(ILjava/lang/String;Z)I

    move-result v15

    move-object/from16 p1, v4

    .line 220
    array-length v4, v9

    if-le v4, v15, :cond_40

    if-nez v10, :cond_3d

    .line 221
    const-string v1, "withResponse"

    goto :goto_f

    :cond_3d
    const-string v1, "withoutResponse"

    :goto_f
    if-nez v10, :cond_3e

    if-eqz v0, :cond_3f

    .line 222
    const-string v39, ", allowLongWrite"

    :cond_3e
    :goto_10
    move-object/from16 v0, v39

    goto :goto_11

    :cond_3f
    const-string v39, ", noLongWrite"

    goto :goto_10

    .line 223
    :goto_11
    new-instance v2, Ljava/lang/StringBuilder;

    move-object/from16 v3, v25

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v3, " > max: "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v15}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v3, " ("

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, ")"

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 224
    move-object/from16 v1, p2

    check-cast v1, LM2/f;

    const/4 v4, 0x0

    invoke-virtual {v1, v12, v0, v4}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    goto/16 :goto_4

    :cond_40
    if-nez p1, :cond_41

    move-object/from16 v0, v39

    goto :goto_12

    :cond_41
    move-object/from16 v0, p1

    .line 225
    :goto_12
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 226
    iget-object v1, v13, LA2/l;->y:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v1, v0, v9}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 227
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v3, 0x21

    if-lt v0, v3, :cond_42

    .line 228
    invoke-static {v2, v14, v9, v11}, LA2/b;->b(Landroid/bluetooth/BluetoothGatt;Landroid/bluetooth/BluetoothGattCharacteristic;[BI)I

    move-result v0

    if-eqz v0, :cond_44

    .line 229
    new-instance v1, Ljava/lang/StringBuilder;

    move-object/from16 v2, v23

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {v0}, LA2/l;->g(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 230
    move-object/from16 v1, p2

    check-cast v1, LM2/f;

    const/4 v4, 0x0

    invoke-virtual {v1, v12, v0, v4}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_4
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 231
    invoke-virtual/range {v22 .. v22}, Ljava/util/concurrent/Semaphore;->release()V

    return-void

    .line 232
    :cond_42
    :try_start_8
    invoke-virtual {v14, v9}, Landroid/bluetooth/BluetoothGattCharacteristic;->setValue([B)Z

    move-result v0

    if-nez v0, :cond_43

    .line 233
    const-string v0, "characteristic.setValue() returned false"

    move-object/from16 v1, p2

    check-cast v1, LM2/f;

    const/4 v4, 0x0

    invoke-virtual {v1, v12, v0, v4}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    goto/16 :goto_4

    .line 234
    :cond_43
    invoke-virtual {v14, v11}, Landroid/bluetooth/BluetoothGattCharacteristic;->setWriteType(I)V

    .line 235
    invoke-virtual {v2, v14}, Landroid/bluetooth/BluetoothGatt;->writeCharacteristic(Landroid/bluetooth/BluetoothGattCharacteristic;)Z

    move-result v0

    if-nez v0, :cond_44

    .line 236
    const-string v0, "gatt.writeCharacteristic() returned false"

    move-object/from16 v1, p2

    check-cast v1, LM2/f;

    const/4 v4, 0x0

    invoke-virtual {v1, v12, v0, v4}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    goto/16 :goto_4

    .line 237
    :cond_44
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    move-object/from16 v1, p2

    check-cast v1, LM2/f;

    invoke-virtual {v1, v0}, LM2/f;->c(Ljava/lang/Object;)V

    goto/16 :goto_4

    .line 238
    :pswitch_e
    invoke-virtual {v0}, Lh3/m;->b()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/HashMap;

    .line 239
    invoke-virtual {v0, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    .line 240
    invoke-virtual {v0, v15}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    .line 241
    invoke-virtual {v0, v12}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    .line 242
    invoke-virtual {v0, v6}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    .line 243
    invoke-virtual {v0, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    .line 244
    invoke-virtual {v2, v1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/bluetooth/BluetoothGatt;

    if-nez v1, :cond_45

    .line 245
    move-object/from16 v0, p2

    check-cast v0, LM2/f;

    move-object/from16 v2, v42

    const/4 v4, 0x0

    invoke-virtual {v0, v2, v14, v4}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    goto/16 :goto_4

    :cond_45
    move-object/from16 v2, v42

    .line 246
    invoke-static {v1, v3, v4, v6, v0}, LA2/l;->u(Landroid/bluetooth/BluetoothGatt;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)LT2/d;

    move-result-object v0

    .line 247
    iget-object v3, v0, LT2/d;->m:Ljava/lang/Object;

    check-cast v3, Ljava/lang/String;

    if-eqz v3, :cond_46

    .line 248
    move-object/from16 v0, p2

    check-cast v0, LM2/f;

    const/4 v4, 0x0

    invoke-virtual {v0, v2, v3, v4}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    goto/16 :goto_4

    .line 249
    :cond_46
    iget-object v0, v0, LT2/d;->l:Ljava/lang/Object;

    check-cast v0, Landroid/bluetooth/BluetoothGattCharacteristic;

    .line 250
    invoke-virtual {v0}, Landroid/bluetooth/BluetoothGattCharacteristic;->getProperties()I

    move-result v3

    const/16 v21, 0x2

    and-int/lit8 v3, v3, 0x2

    if-nez v3, :cond_47

    .line 251
    const-string v0, "The READ property is not supported by this BLE characteristic"

    move-object/from16 v1, p2

    check-cast v1, LM2/f;

    const/4 v4, 0x0

    invoke-virtual {v1, v2, v0, v4}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    goto/16 :goto_4

    .line 252
    :cond_47
    invoke-virtual {v1, v0}, Landroid/bluetooth/BluetoothGatt;->readCharacteristic(Landroid/bluetooth/BluetoothGattCharacteristic;)Z

    move-result v0

    if-nez v0, :cond_48

    .line 253
    const-string v0, "gatt.readCharacteristic() returned false"

    move-object/from16 v1, p2

    check-cast v1, LM2/f;

    const/4 v4, 0x0

    invoke-virtual {v1, v2, v0, v4}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    goto/16 :goto_4

    .line 254
    :cond_48
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    move-object/from16 v1, p2

    check-cast v1, LM2/f;

    invoke-virtual {v1, v0}, LM2/f;->c(Ljava/lang/Object;)V

    goto/16 :goto_4

    .line 255
    :pswitch_f
    move-object/from16 v6, v19

    check-cast v6, Ljava/lang/String;

    .line 256
    invoke-virtual {v2, v6}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/bluetooth/BluetoothGatt;

    if-nez v0, :cond_49

    .line 257
    move-object/from16 v0, p2

    check-cast v0, LM2/f;

    move-object/from16 v1, v41

    const/4 v4, 0x0

    invoke-virtual {v0, v1, v14, v4}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    goto/16 :goto_4

    :cond_49
    move-object/from16 v1, v41

    .line 258
    invoke-virtual {v0}, Landroid/bluetooth/BluetoothGatt;->discoverServices()Z

    move-result v0

    if-nez v0, :cond_4a

    .line 259
    const-string v0, "gatt.discoverServices() returned false"

    move-object/from16 v2, p2

    check-cast v2, LM2/f;

    const/4 v4, 0x0

    invoke-virtual {v2, v1, v0, v4}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    goto/16 :goto_4

    .line 260
    :cond_4a
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    move-object/from16 v1, p2

    check-cast v1, LM2/f;

    invoke-virtual {v1, v0}, LM2/f;->c(Ljava/lang/Object;)V

    goto/16 :goto_4

    .line 261
    :pswitch_10
    move-object/from16 v6, v19

    check-cast v6, Ljava/lang/String;

    .line 262
    iget-object v0, v13, LA2/l;->t:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v0, v6}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/bluetooth/BluetoothGatt;

    if-eqz v0, :cond_4b

    .line 263
    const-string v1, "disconnect: cancelling connection in progress"

    const/4 v3, 0x5

    invoke-virtual {v13, v3, v1}, LA2/l;->v(ILjava/lang/String;)V

    :cond_4b
    if-nez v0, :cond_4c

    .line 264
    invoke-virtual {v2, v6}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/bluetooth/BluetoothGatt;

    :cond_4c
    if-nez v0, :cond_4d

    .line 265
    iget-object v0, v13, LA2/l;->x:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v0, v6}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/bluetooth/BluetoothGatt;

    if-eqz v0, :cond_4d

    .line 266
    const-string v1, "already disconnected. disabling autoconnect"

    const/4 v3, 0x5

    invoke-virtual {v13, v3, v1}, LA2/l;->v(ILjava/lang/String;)V

    .line 267
    iget-object v1, v13, LA2/l;->x:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v1, v6}, Ljava/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 268
    invoke-virtual {v0}, Landroid/bluetooth/BluetoothGatt;->disconnect()V

    .line 269
    invoke-virtual {v0}, Landroid/bluetooth/BluetoothGatt;->close()V

    .line 270
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    move-object/from16 v1, p2

    check-cast v1, LM2/f;

    invoke-virtual {v1, v0}, LM2/f;->c(Ljava/lang/Object;)V
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_4
    .catchall {:try_start_8 .. :try_end_8} :catchall_3

    .line 271
    invoke-virtual/range {v22 .. v22}, Ljava/util/concurrent/Semaphore;->release()V

    return-void

    :cond_4d
    if-nez v0, :cond_4e

    .line 272
    :try_start_9
    const-string v0, "already disconnected"

    const/4 v3, 0x5

    invoke-virtual {v13, v3, v0}, LA2/l;->v(ILjava/lang/String;)V

    .line 273
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    move-object/from16 v1, p2

    check-cast v1, LM2/f;

    invoke-virtual {v1, v0}, LM2/f;->c(Ljava/lang/Object;)V
    :try_end_9
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_4
    .catchall {:try_start_9 .. :try_end_9} :catchall_3

    .line 274
    invoke-virtual/range {v22 .. v22}, Ljava/util/concurrent/Semaphore;->release()V

    return-void

    .line 275
    :cond_4e
    :try_start_a
    iget-object v1, v13, LA2/l;->x:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v1, v6}, Ljava/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 276
    invoke-virtual {v0}, Landroid/bluetooth/BluetoothGatt;->disconnect()V

    .line 277
    iget-object v1, v13, LA2/l;->t:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v1, v6}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    if-eqz v1, :cond_4f

    .line 278
    iget-object v1, v13, LA2/l;->t:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v1, v6}, Ljava/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 279
    invoke-virtual {v0}, Landroid/bluetooth/BluetoothGatt;->close()V

    .line 280
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 281
    invoke-virtual {v0, v4, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 282
    const-string v1, "connection_state"

    move-object/from16 v3, v20

    invoke-virtual {v0, v1, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 283
    const-string v1, "disconnect_reason_code"

    const v2, 0x16afeca

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 284
    const-string v1, "disconnect_reason_string"

    const-string v2, "connection canceled"

    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 285
    const-string v1, "OnConnectionStateChanged"

    invoke-virtual {v13, v1, v0}, LA2/l;->s(Ljava/lang/String;Ljava/util/HashMap;)V

    .line 286
    :cond_4f
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    move-object/from16 v1, p2

    check-cast v1, LM2/f;

    invoke-virtual {v1, v0}, LM2/f;->c(Ljava/lang/Object;)V

    goto/16 :goto_4

    :pswitch_11
    const/4 v15, 0x1

    .line 287
    invoke-virtual {v0}, Lh3/m;->b()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/HashMap;

    .line 288
    invoke-virtual {v0, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    .line 289
    const-string v2, "auto_connect"

    invoke-virtual {v0, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-eqz v0, :cond_50

    move v2, v15

    goto :goto_13

    :cond_50
    const/4 v2, 0x0

    .line 290
    :goto_13
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 291
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v4, 0x1f

    if-lt v3, v4, :cond_51

    move-object/from16 v3, v44

    .line 292
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 293
    :cond_51
    new-instance v3, LA2/f;

    move-object/from16 v4, p2

    check-cast v4, LM2/f;

    invoke-direct {v3, v13, v4, v1, v2}, LA2/f;-><init>(LA2/l;LM2/f;Ljava/lang/String;Z)V

    invoke-virtual {v13, v0, v3}, LA2/l;->l(Ljava/util/ArrayList;LA2/k;)V

    goto/16 :goto_4

    :pswitch_12
    move-object/from16 v3, v44

    .line 294
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 295
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v4, 0x1f

    if-lt v1, v4, :cond_52

    .line 296
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 297
    :cond_52
    new-instance v1, LA2/d;

    move-object/from16 v2, p2

    check-cast v2, LM2/f;

    const/4 v3, 0x3

    invoke-direct {v1, v13, v2, v3}, LA2/d;-><init>(LA2/l;LM2/f;I)V

    invoke-virtual {v13, v0, v1}, LA2/l;->l(Ljava/util/ArrayList;LA2/k;)V

    goto/16 :goto_4

    .line 298
    :pswitch_13
    iget-object v0, v13, LA2/l;->n:Landroid/bluetooth/BluetoothAdapter;

    invoke-virtual {v0}, Landroid/bluetooth/BluetoothAdapter;->getBluetoothLeScanner()Landroid/bluetooth/le/BluetoothLeScanner;

    move-result-object v0

    if-eqz v0, :cond_53

    .line 299
    invoke-virtual {v13}, LA2/l;->q()Landroid/bluetooth/le/ScanCallback;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/bluetooth/le/BluetoothLeScanner;->stopScan(Landroid/bluetooth/le/ScanCallback;)V

    const/4 v0, 0x0

    .line 300
    iput-boolean v0, v13, LA2/l;->o:Z

    .line 301
    :cond_53
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    move-object/from16 v1, p2

    check-cast v1, LM2/f;

    invoke-virtual {v1, v0}, LM2/f;->c(Ljava/lang/Object;)V

    goto/16 :goto_4

    :pswitch_14
    move-object/from16 v3, v44

    .line 302
    invoke-virtual {v0}, Lh3/m;->b()Ljava/lang/Object;

    move-result-object v0

    move-object v11, v0

    check-cast v11, Ljava/util/HashMap;

    .line 303
    const-string v0, "with_services"

    invoke-virtual {v11, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    move-object v5, v0

    check-cast v5, Ljava/util/List;

    .line 304
    const-string v0, "with_remote_ids"

    invoke-virtual {v11, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    move-object v6, v0

    check-cast v6, Ljava/util/List;

    .line 305
    const-string v0, "with_names"

    invoke-virtual {v11, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    move-object v7, v0

    check-cast v7, Ljava/util/List;

    .line 306
    const-string v0, "with_keywords"

    invoke-virtual {v11, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    move-object v8, v0

    check-cast v8, Ljava/util/List;

    .line 307
    const-string v0, "with_msd"

    invoke-virtual {v11, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    move-object v9, v0

    check-cast v9, Ljava/util/List;

    .line 308
    const-string v0, "with_service_data"

    invoke-virtual {v11, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    move-object v10, v0

    check-cast v10, Ljava/util/List;

    .line 309
    const-string v0, "continuous_updates"

    invoke-virtual {v11, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 310
    const-string v0, "android_legacy"

    invoke-virtual {v11, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    .line 311
    const-string v0, "android_scan_mode"

    invoke-virtual {v11, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    .line 312
    const-string v1, "android_uses_fine_location"

    invoke-virtual {v11, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    .line 313
    const-string v2, "android_check_location_services"

    invoke-virtual {v11, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-eqz v2, :cond_54

    .line 314
    invoke-virtual {v13}, LA2/l;->t()Z

    move-result v2

    if-nez v2, :cond_54

    .line 315
    const-string v0, "startScan"

    const-string v1, "Location services are required for Bluetooth scan"

    move-object/from16 v2, p2

    check-cast v2, LM2/f;

    const/4 v4, 0x0

    invoke-virtual {v2, v0, v1, v4}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V
    :try_end_a
    .catch Ljava/lang/Exception; {:try_start_a .. :try_end_a} :catch_4
    .catchall {:try_start_a .. :try_end_a} :catchall_3

    .line 316
    invoke-virtual/range {v22 .. v22}, Ljava/util/concurrent/Semaphore;->release()V

    return-void

    .line 317
    :cond_54
    :try_start_b
    new-instance v12, Ljava/util/ArrayList;

    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    .line 318
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v14, 0x1f

    if-lt v2, v14, :cond_56

    .line 319
    const-string v14, "android.permission.BLUETOOTH_SCAN"

    invoke-virtual {v12, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    if-eqz v1, :cond_55

    .line 320
    const-string v1, "android.permission.ACCESS_FINE_LOCATION"

    invoke-virtual {v12, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 321
    :cond_55
    invoke-virtual {v12, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_56
    const/16 v1, 0x1e

    if-gt v2, v1, :cond_57

    .line 322
    const-string v1, "android.permission.ACCESS_FINE_LOCATION"

    invoke-virtual {v12, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_57
    move v3, v0

    .line 323
    new-instance v0, LA2/e;

    move-object/from16 v2, p2

    check-cast v2, LM2/f;
    :try_end_b
    .catch Ljava/lang/Exception; {:try_start_b .. :try_end_b} :catch_4
    .catchall {:try_start_b .. :try_end_b} :catchall_3

    move-object v1, v13

    :try_start_c
    invoke-direct/range {v0 .. v11}, LA2/e;-><init>(LA2/l;LM2/f;IZLjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/HashMap;)V

    invoke-virtual {v1, v12, v0}, LA2/l;->l(Ljava/util/ArrayList;LA2/k;)V

    goto/16 :goto_17

    :pswitch_15
    move-object v1, v13

    move-object/from16 v3, v44

    .line 324
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 325
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v4, 0x1f

    if-lt v2, v4, :cond_58

    .line 326
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_58
    const/16 v3, 0x1e

    if-gt v2, v3, :cond_59

    .line 327
    const-string v2, "android.permission.BLUETOOTH"

    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 328
    :cond_59
    new-instance v2, LA2/d;

    move-object/from16 v3, p2

    check-cast v3, LM2/f;

    const/4 v4, 0x2

    invoke-direct {v2, v1, v3, v4}, LA2/d;-><init>(LA2/l;LM2/f;I)V

    invoke-virtual {v1, v0, v2}, LA2/l;->l(Ljava/util/ArrayList;LA2/k;)V

    goto/16 :goto_17

    :pswitch_16
    move-object v1, v13

    move-object/from16 v3, v44

    .line 329
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 330
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v4, 0x1f

    if-lt v2, v4, :cond_5a

    .line 331
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_5a
    const/16 v3, 0x1e

    if-gt v2, v3, :cond_5b

    .line 332
    const-string v2, "android.permission.BLUETOOTH"

    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 333
    :cond_5b
    new-instance v2, LA2/d;

    move-object/from16 v3, p2

    check-cast v3, LM2/f;

    const/4 v4, 0x1

    invoke-direct {v2, v1, v3, v4}, LA2/d;-><init>(LA2/l;LM2/f;I)V

    invoke-virtual {v1, v0, v2}, LA2/l;->l(Ljava/util/ArrayList;LA2/k;)V
    :try_end_c
    .catch Ljava/lang/Exception; {:try_start_c .. :try_end_c} :catch_2
    .catchall {:try_start_c .. :try_end_c} :catchall_1

    goto/16 :goto_17

    :pswitch_17
    move-object v1, v13

    const/16 v34, 0x3

    .line 334
    :try_start_d
    iget-object v0, v1, LA2/l;->n:Landroid/bluetooth/BluetoothAdapter;

    invoke-virtual {v0}, Landroid/bluetooth/BluetoothAdapter;->getState()I

    move-result v0
    :try_end_d
    .catch Ljava/lang/Exception; {:try_start_d .. :try_end_d} :catch_5
    .catchall {:try_start_d .. :try_end_d} :catchall_1

    goto :goto_14

    :catch_5
    const/4 v0, -0x1

    .line 335
    :goto_14
    :try_start_e
    new-instance v2, Ljava/util/HashMap;

    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 336
    const-string v3, "adapter_state"

    packed-switch v0, :pswitch_data_1

    const/16 v16, 0x0

    goto :goto_15

    :pswitch_18
    const/16 v16, 0x5

    goto :goto_15

    :pswitch_19
    move/from16 v16, v29

    goto :goto_15

    :pswitch_1a
    move/from16 v16, v34

    goto :goto_15

    :pswitch_1b
    const/4 v0, 0x6

    move/from16 v16, v0

    :goto_15
    invoke-static/range {v16 .. v16}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v2, v3, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 337
    move-object/from16 v0, p2

    check-cast v0, LM2/f;

    invoke-virtual {v0, v2}, LM2/f;->c(Ljava/lang/Object;)V

    goto/16 :goto_17

    :pswitch_1c
    move-object v1, v13

    move-object/from16 v3, v44

    .line 338
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 339
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v4, 0x1f

    if-lt v2, v4, :cond_5c

    .line 340
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_5c
    const/16 v3, 0x1e

    if-gt v2, v3, :cond_5d

    .line 341
    const-string v2, "android.permission.BLUETOOTH"

    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 342
    :cond_5d
    new-instance v2, LA2/d;

    move-object/from16 v3, p2

    check-cast v3, LM2/f;

    const/4 v4, 0x0

    invoke-direct {v2, v1, v3, v4}, LA2/d;-><init>(LA2/l;LM2/f;I)V

    invoke-virtual {v1, v0, v2}, LA2/l;->l(Ljava/util/ArrayList;LA2/k;)V

    goto/16 :goto_17

    :pswitch_1d
    move-object v1, v13

    const/4 v15, 0x1

    .line 343
    iget-object v0, v1, LA2/l;->n:Landroid/bluetooth/BluetoothAdapter;

    if-eqz v0, :cond_5e

    move v2, v15

    goto :goto_16

    :cond_5e
    const/4 v2, 0x0

    :goto_16
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    move-object/from16 v2, p2

    check-cast v2, LM2/f;

    invoke-virtual {v2, v0}, LM2/f;->c(Ljava/lang/Object;)V

    goto/16 :goto_17

    :pswitch_1e
    move-object v1, v13

    .line 344
    move-object/from16 v6, v19

    check-cast v6, Ljava/lang/Integer;

    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    move-result v0

    .line 345
    invoke-static {}, LA2/j;->_values()[I

    move-result-object v2

    aget v0, v2, v0

    iput v0, v1, LA2/l;->K:I

    .line 346
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    move-object/from16 v2, p2

    check-cast v2, LM2/f;

    invoke-virtual {v2, v0}, LM2/f;->c(Ljava/lang/Object;)V

    goto/16 :goto_17

    :pswitch_1f
    move-object v1, v13

    .line 347
    new-instance v0, Ljava/lang/StringBuilder;

    move-object/from16 v3, v18

    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2}, Ljava/util/concurrent/ConcurrentHashMap;->size()I

    move-result v3

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const/4 v3, 0x5

    invoke-virtual {v1, v3, v0}, LA2/l;->v(ILjava/lang/String;)V

    .line 348
    invoke-virtual {v2}, Ljava/util/concurrent/ConcurrentHashMap;->size()I

    move-result v0

    if-nez v0, :cond_5f

    .line 349
    const-string v0, "Hot Restart: complete"

    invoke-virtual {v1, v3, v0}, LA2/l;->v(ILjava/lang/String;)V

    .line 350
    :cond_5f
    invoke-virtual {v2}, Ljava/util/concurrent/ConcurrentHashMap;->size()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    move-object/from16 v2, p2

    check-cast v2, LM2/f;

    invoke-virtual {v2, v0}, LM2/f;->c(Ljava/lang/Object;)V

    goto :goto_17

    :pswitch_20
    move-object v1, v13

    .line 351
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    move-object/from16 v2, p2

    check-cast v2, LM2/f;

    invoke-virtual {v2, v0}, LM2/f;->c(Ljava/lang/Object;)V

    goto :goto_17

    :pswitch_21
    move-object v1, v13

    move-object/from16 v3, v20

    .line 352
    iget-object v0, v1, LA2/l;->n:Landroid/bluetooth/BluetoothAdapter;

    if-nez v0, :cond_60

    .line 353
    move-object/from16 v0, p2

    check-cast v0, LM2/f;

    invoke-virtual {v0, v3}, LM2/f;->c(Ljava/lang/Object;)V

    goto :goto_17

    .line 354
    :cond_60
    invoke-virtual {v0}, Landroid/bluetooth/BluetoothAdapter;->getBluetoothLeScanner()Landroid/bluetooth/le/BluetoothLeScanner;

    move-result-object v0

    if-eqz v0, :cond_61

    .line 355
    iget-boolean v3, v1, LA2/l;->o:Z

    if-eqz v3, :cond_61

    .line 356
    const-string v3, "calling stopScan (flutterRestart)"

    const/4 v6, 0x5

    invoke-virtual {v1, v6, v3}, LA2/l;->v(ILjava/lang/String;)V

    .line 357
    invoke-virtual {v1}, LA2/l;->q()Landroid/bluetooth/le/ScanCallback;

    move-result-object v3

    invoke-virtual {v0, v3}, Landroid/bluetooth/le/BluetoothLeScanner;->stopScan(Landroid/bluetooth/le/ScanCallback;)V

    const/4 v0, 0x0

    .line 358
    iput-boolean v0, v1, LA2/l;->o:Z

    :cond_61
    move-object/from16 v0, v40

    .line 359
    invoke-virtual {v1, v0}, LA2/l;->k(Ljava/lang/String;)V

    .line 360
    new-instance v0, Ljava/lang/StringBuilder;

    move-object/from16 v3, v17

    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2}, Ljava/util/concurrent/ConcurrentHashMap;->size()I

    move-result v3

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const/4 v3, 0x5

    invoke-virtual {v1, v3, v0}, LA2/l;->v(ILjava/lang/String;)V

    .line 361
    invoke-virtual {v2}, Ljava/util/concurrent/ConcurrentHashMap;->size()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    move-object/from16 v2, p2

    check-cast v2, LM2/f;

    invoke-virtual {v2, v0}, LM2/f;->c(Ljava/lang/Object;)V
    :try_end_e
    .catch Ljava/lang/Exception; {:try_start_e .. :try_end_e} :catch_2
    .catchall {:try_start_e .. :try_end_e} :catchall_1

    .line 362
    :goto_17
    invoke-virtual/range {v22 .. v22}, Ljava/util/concurrent/Semaphore;->release()V

    return-void

    .line 363
    :goto_18
    :try_start_f
    new-instance v2, Ljava/io/StringWriter;

    invoke-direct {v2}, Ljava/io/StringWriter;-><init>()V

    .line 364
    new-instance v3, Ljava/io/PrintWriter;

    invoke-direct {v3, v2}, Ljava/io/PrintWriter;-><init>(Ljava/io/Writer;)V

    .line 365
    invoke-virtual {v0, v3}, Ljava/lang/Throwable;->printStackTrace(Ljava/io/PrintWriter;)V

    .line 366
    invoke-virtual {v2}, Ljava/io/StringWriter;->toString()Ljava/lang/String;

    move-result-object v2

    .line 367
    const-string v3, "androidException"

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    move-object/from16 v4, p2

    check-cast v4, LM2/f;

    invoke-virtual {v4, v3, v0, v2}, LM2/f;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_1

    .line 368
    invoke-virtual/range {v22 .. v22}, Ljava/util/concurrent/Semaphore;->release()V

    return-void

    :goto_19
    invoke-virtual/range {v22 .. v22}, Ljava/util/concurrent/Semaphore;->release()V

    .line 369
    throw v0

    :sswitch_data_0
    .sparse-switch
        -0x7eeb0201 -> :sswitch_1d
        -0x6cb87408 -> :sswitch_1c
        -0x65758308 -> :sswitch_1b
        -0x64557bdb -> :sswitch_1a
        -0x4f5919ad -> :sswitch_19
        -0x4d900352 -> :sswitch_18
        -0x43640ca6 -> :sswitch_17
        -0x398c784e -> :sswitch_16
        -0x37edd72f -> :sswitch_15
        -0x33b65cf3 -> :sswitch_14
        -0x3367a0c4 -> :sswitch_13
        -0x1278eede -> :sswitch_12
        -0x7b7986f -> :sswitch_11
        -0x34866bc -> :sswitch_10
        0x235fe9f -> :sswitch_f
        0x7d5e9e6 -> :sswitch_e
        0x9acdec2 -> :sswitch_d
        0xc5185a5 -> :sswitch_c
        0x18489b04 -> :sswitch_b
        0x1f9d589c -> :sswitch_a
        0x369c4cd8 -> :sswitch_9
        0x38b478ea -> :sswitch_8
        0x4172c567 -> :sswitch_7
        0x450f16a4 -> :sswitch_6
        0x519471df -> :sswitch_5
        0x6039f367 -> :sswitch_4
        0x6305eb86 -> :sswitch_3
        0x6635719f -> :sswitch_2
        0x66c50fdc -> :sswitch_1
        0x71ed9afb -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_21
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch

    :pswitch_data_1
    .packed-switch 0xa
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
    .end packed-switch
.end method

.method public final onReattachedToActivityForConfigChanges(Le3/b;)V
    .locals 2

    .line 1
    const/4 v0, 0x5

    .line 2
    const-string v1, "onReattachedToActivityForConfigChanges"

    .line 3
    .line 4
    invoke-virtual {p0, v0, v1}, LA2/l;->v(ILjava/lang/String;)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p1}, LA2/l;->onAttachedToActivity(Le3/b;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final q()Landroid/bluetooth/le/ScanCallback;
    .locals 1

    .line 1
    iget-object v0, p0, LA2/l;->I:LA2/h;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, LA2/h;

    .line 6
    .line 7
    invoke-direct {v0, p0}, LA2/h;-><init>(LA2/l;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, LA2/l;->I:LA2/h;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, LA2/l;->I:LA2/h;

    .line 13
    .line 14
    return-object v0
.end method

.method public final s(Ljava/lang/String;Ljava/util/HashMap;)V
    .locals 3

    .line 1
    new-instance v0, Landroid/os/Handler;

    .line 2
    .line 3
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 8
    .line 9
    .line 10
    new-instance v1, LA2/c;

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    invoke-direct {v1, p0, p1, p2, v2}, LA2/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final t()Z
    .locals 4

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1f

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget-object v1, p0, LA2/l;->p:Ld3/a;

    .line 9
    .line 10
    iget-object v1, v1, Ld3/a;->a:Landroid/content/Context;

    .line 11
    .line 12
    const/16 v2, 0x1c

    .line 13
    .line 14
    const/4 v3, 0x0

    .line 15
    if-lt v0, v2, :cond_1

    .line 16
    .line 17
    const-string v0, "location"

    .line 18
    .line 19
    invoke-virtual {v1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    check-cast v0, Landroid/location/LocationManager;

    .line 24
    .line 25
    if-eqz v0, :cond_2

    .line 26
    .line 27
    invoke-static {v0}, LC/a;->t(Landroid/location/LocationManager;)Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_2

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    invoke-virtual {v1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    const-string v1, "location_mode"

    .line 39
    .line 40
    invoke-static {v0, v1, v3}, Landroid/provider/Settings$Secure;->getInt(Landroid/content/ContentResolver;Ljava/lang/String;I)I

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-eqz v0, :cond_2

    .line 45
    .line 46
    :goto_0
    const/4 v0, 0x1

    .line 47
    return v0

    .line 48
    :cond_2
    return v3
.end method

.method public final v(ILjava/lang/String;)V
    .locals 3

    .line 1
    invoke-static {p1}, LM/i;->a(I)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget v1, p0, LA2/l;->K:I

    .line 6
    .line 7
    invoke-static {v1}, LM/i;->a(I)I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-le v0, v1, :cond_0

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    invoke-static {p1}, LM/i;->a(I)I

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    const/4 v0, 0x1

    .line 19
    const-string v1, "[FBP] "

    .line 20
    .line 21
    const-string v2, "[FBP-Android]"

    .line 22
    .line 23
    if-eq p1, v0, :cond_3

    .line 24
    .line 25
    const/4 v0, 0x2

    .line 26
    if-eq p1, v0, :cond_2

    .line 27
    .line 28
    const/4 v0, 0x4

    .line 29
    if-eq p1, v0, :cond_1

    .line 30
    .line 31
    new-instance p1, Ljava/lang/StringBuilder;

    .line 32
    .line 33
    invoke-direct {p1, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    invoke-static {v2, p1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 44
    .line 45
    .line 46
    return-void

    .line 47
    :cond_1
    new-instance p1, Ljava/lang/StringBuilder;

    .line 48
    .line 49
    invoke-direct {p1, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    invoke-static {v2, p1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 60
    .line 61
    .line 62
    return-void

    .line 63
    :cond_2
    new-instance p1, Ljava/lang/StringBuilder;

    .line 64
    .line 65
    invoke-direct {p1, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    invoke-static {v2, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 76
    .line 77
    .line 78
    return-void

    .line 79
    :cond_3
    new-instance p1, Ljava/lang/StringBuilder;

    .line 80
    .line 81
    invoke-direct {p1, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    invoke-static {v2, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 92
    .line 93
    .line 94
    return-void
.end method
