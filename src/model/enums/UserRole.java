package model.enums;

/**
 * ------------------------------------------------------------
 * MoneyFlow - Personal Finance Tracker
 * ------------------------------------------------------------
 * Enum Name : UserRole
 *
 * Description:
 * Represents the role of a user in the system.
 *
 * ADMIN  -> Full system access.
 * MEMBER -> Regular user with personal finance management access.
 *
 * This enum is used throughout the application instead of
 * raw String values to improve code readability and reduce
 * typing mistakes.
 *
 * Author : Hamim Ahmed
 * ------------------------------------------------------------
 */

public enum UserRole {

    ADMIN,
    MEMBER

}