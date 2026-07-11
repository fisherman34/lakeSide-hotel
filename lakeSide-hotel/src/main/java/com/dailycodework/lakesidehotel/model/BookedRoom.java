package com.dailycodework.lakesidehotel.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

// @Entityは Jakarta Persistence (JPA) のアノテーションです
// このクラスがデータベースのテーブルに対応するエンティティであることを表します。
@Entity

// Lombok のアノテーション、全てのフィールドの getter を自動生成します。
@Getter

// Lombok のアノテーション、全てのフィールドの setter を自動生成します。
@Setter

// Lombok のアノテーション、全てのフィールドを引数に持つコンストラクタを自動生成します。
@AllArgsConstructor

// Lombok のアノテーション、引数なしのコンストラクタを自動生成します。
// JPA（Hibernate）はデータベースからオブジェクトを生成するときにnew BookedRoom();を内部で呼びます。
// そのため、Entityには引数なしコンストラクタが必須です。
@NoArgsConstructor

public class BookedRoom {
    // @Id はこのフィールドがテーブルの主キー（Primary Key）です
    @Id
    // @GeneratedValue は主キーの値が自動生成されることを示します。
    // IDENTITYはデータベース側のAUTO_INCREMENT（自動採番）を使う
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long bookingId;

    // @Column は JPA (Jakarta Persistence) のアノテーションで、Javaクラスのフィールドと
    // データベースのカラムを対応付けるために使用します。
    // @Column(name = "check_In")はJavaの checkInDate フィールドは、データベースの check_In カラムに対応します。
    @Column(name = "check_In")
    private LocalDate checkInDate;

    @Column(name = "check_Out")
    private LocalDate checkOutDate;

    @Column(name = "guest_FullName")
    private String guestFullName;

    @Column(name = "guest_Email")
    private String guestEmail;

    @Column(name = "adults")
    private int NumOfAdults;

    @Column(name = "children")
    private int NumOfChildren;

    @Column(name = "total_guest")
    private int totalNumberOfGuest;

    @Column(name = "confirmation_Code")
    private String bookingConfirmationCode;

    // このクラスは Room と多対1（Many-to-One）の関係です
    // 「多くの BookedRoom（予約）が、1つの Room（部屋）に対応する」
    // FetchType.LAZYは必要になるまでRoomを読み込まないという意味です。
    // 通常はLAZYの方が高速です
    @ManyToOne(fetch = FetchType.LAZY)

    // 外部キー（Foreign Key）のカラム名を指定する
    @JoinColumn(name = "room_id")
    private Room room;

    public void calculateTotalNumberOfGuest() {
        this.totalNumberOfGuest = this.NumOfChildren + this.NumOfAdults;
    }

    public void setNumOfAdults(int numOfAdults) {
        NumOfAdults = numOfAdults;
        calculateTotalNumberOfGuest();
    }

    public void setNumOfChildren(int numOfChildren) {
        NumOfChildren = numOfChildren;
        calculateTotalNumberOfGuest();
    }

    public void setBookingConfirmationCode(String bookingConfirmationCode) {
        this.bookingConfirmationCode = bookingConfirmationCode;
    }
}

