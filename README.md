# 🎮 FlashStick

**An Android-to-PC virtual game controller for Windows gaming.**

FlashStick aims to transform an Android smartphone into a customizable virtual Xbox-compatible gamepad for PC games.

## ✨ Planned Features

- Low-latency USB-C connectivity
- Bluetooth wireless connectivity
- Dual analog sticks
- D-pad and ABXY buttons
- Analog triggers and bumpers
- Start and Select controls
- Customizable controller layouts
- Adjustable analog sensitivity and deadzones
- Reliable button press and release handling
- Xbox, PlayStation and Nintendo-inspired layouts

## 🏗️ Architecture

```text
[ Android Application ]
    Kotlin + Jetpack Compose
             |
             | USB-C via ADB
             | (TCP communication)
             |
             v
[ Windows Companion Receiver ]
             |
             v
[ Virtual Xbox Controller ]
             |
             v
[ Windows PC Games ]
```

Bluetooth connectivity will be developed after the USB implementation.

## 🛠️ Technology Stack

| Component | Technology |
|---|---|
| Android application | Kotlin |
| UI framework | Jetpack Compose |
| Windows receiver | Rust |
| USB communication | ADB |
| Data transport | TCP + Binary Packets |
| Version control | Git + GitHub |

## 🚀 Development Roadmap

- [x] Android Studio project setup
- [ ] Initial GitHub integration
- [ ] Controller interface
- [ ] Touch input handling
- [ ] USB communication
- [ ] Rust Windows receiver
- [ ] Virtual Xbox controller integration
- [ ] Windows gamepad testing
- [ ] Bluetooth support
- [ ] Controller layout customization
- [ ] Latency optimization

## 🎯 Project Goal

Build a lightweight, reliable and responsive Android-to-PC controller that works with Windows games through a virtual Xbox-compatible gamepad.

**Status:** Early Development

---

*FlashStick — Your phone, your controller.*
