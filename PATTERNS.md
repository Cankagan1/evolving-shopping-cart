# Design Patterns Documentation

## 1. Factory Method Pattern

### Purpose
Used to centralize discount object creation.

### Problem
The initial system used multiple if-else blocks for creating discount types.

### Solution
Factory Method was implemented through the `IndirimFactory` class.

### Related Classes
- Indirim
- OgrenciIndirimi
- VipIndirimi
- BayramIndirimi
- IndirimFactory

### Benefits
- Reduces coupling
- Supports Open/Closed Principle
- Easier extensibility

---

## 2. Decorator Pattern

### Purpose
Allows behavior extension dynamically.

### Problem
Extra coupon functionality could not be added flexibly.

### Solution
Decorator pattern wraps existing discount objects.

### Related Classes
- IndirimDecorator
- EkstraKuponDecorator

### Benefits
- Flexible behavior extension
- Avoids modifying existing code

---

## 3. Facade Pattern

### Purpose
Simplifies complex order operations.

### Problem
Order process involved multiple subsystems.

### Solution
Facade provides a single simplified interface.

### Related Classes
- SiparisFacade

### Benefits
- Simpler usage
- Reduced complexity

---

## 4. Strategy Pattern

### Purpose
Separates algorithms from implementation.

### Problem
Discount calculations were tightly coupled.

### Solution
Each discount algorithm became a separate strategy.

### Related Classes
- Indirim
- OgrenciIndirimi
- VipIndirimi
- BayramIndirimi

### Benefits
- Better flexibility
- Improved maintainability

---

## 5. Observer Pattern

### Purpose
Implements event-based notification system.

### Problem
Notification logic was not modular.

### Solution
Observers receive updates from the order system.

### Related Classes
- Observer
- EmailObserver
- SmsObserver
- Siparis

### Benefits
- Loose coupling
- Easy addition of new notification types