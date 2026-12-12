# FlashStick
Ultra low latency Gamepad Controller powered by Rust, supporting high-speed USB-C and Bluetooth connectivity.
# 🎮 FlashStick (Android-to-PC Xbox Controller)

> Ultra-low latency Gamepad Controller powered by Rust, supporting high-speed USB-C and Bluetooth connectivity.

Turn your Android device into a responsive, virtual Xbox controller for Windows PC gaming. Built with a native **Kotlin** touch interface on Android and a blazing-fast **Rust** companion server on PC to deliver near-zero input lag over wired USB-C (ADB/Socket) or wireless Bluetooth.

---

## ✨ Features

- **Ultra-Low Latency Input:** Powered by a lightweight Rust backend with compact binary packet serialization for 120Hz+ polling rates.
- **Dual Connectivity:**
  - **High-Speed USB-C:** Wired connection via ADB port forwarding for near-instant, interference-free gameplay.
  - **Bluetooth:** Wireless freedom using RFCOMM/SPP or Bluetooth HID profiles.
- **Full Xbox 360/One Layout:** Responsive multi-touch controls including A, B, X, Y, D-Pad, dual analog sticks with configurable deadzones, bumpers (LB/RB), analog triggers (LT/RT), and Menu/View buttons.
- **Plug-and-Play Game Support:** Emulates a standard XInput Xbox controller on Windows via ViGEmBus, working out of the box with Steam, Game Pass, and PC titles.
- **Haptic Feedback (Planned):** Rumble/vibration passthrough from PC games back to your phone's vibration motor.

---

## 🏗️ Architecture

```text
[ Android App (Kotlin + Jetpack Compose) ]
       │
       ├──► USB-C (ADB TCP/UDP Tunnel) ──┐
       └──► Bluetooth (RFCOMM / SPP)   ──┼──► [ Rust PC Server ] ──► [ ViGEmBus ] ──► [ Windows XInput Game ]
```

1. **Android Client (Kotlin):** Captures multi-touch input, calculates analog stick vectors/deadzones, and packs button states into a tiny binary payload.
2. **Transport Layer:** Streams input frames over USB-C (via `adb forward`) or Bluetooth.
3. **PC Companion Server (Rust):** Receives the byte stream asynchronously, parses controller states with zero garbage-collection pauses, and updates the virtual Xbox gamepad.

---

## 📋 Prerequisites

### PC (Windows)
- **Windows 10 / 11**
- **Rust Toolchain:** Install via [rustup.rs](https://rustup.rs)
- **ViGEmBus Driver:** Required for virtual Xbox controller emulation ([ViGEmBus Releases](https://github.com))
- **ADB (Android Debug Bridge):** Required for wired USB-C mode

### Android
- **Android 8.0 (API 26)+**
- **Android Studio** (to build and install the APK)
- **USB Debugging** enabled (for USB-C wired mode)

---

## 🚀 Getting Started

### 1. Clone the Repository
```bash
git clone https://github.com
cd your-repo-name
```

### 2. Start the Rust PC Server
```bash
cd pc-server
cargo run --release
```

### 3. Build & Install the Android App
1. Open the `android-app` folder in **Android Studio**.
2. Connect your Android phone and click **Run** to install the app.

### 4. Connect & Play
- **Via USB-C (Lowest Latency):**
  1. Connect your phone to your PC via USB-C with **USB Debugging** enabled.
  2. Forward the server port using ADB:
     ```bash
     adb forward tcp:7878 tcp:7878
     ```
  3. Open the app, select **USB-C Mode**, and tap **Connect**.
- **Via Bluetooth:**
  1. Pair your Android phone with your Windows PC in Bluetooth settings.
  2. Open the app, select **Bluetooth Mode**, choose your PC, and tap **Connect**.

---

## 🗺️ Roadmap

- [x] Project architecture & repository setup
- [ ] Core Rust server with ViGEmBus XInput integration
- [ ] Kotlin + Jetpack Compose Xbox controller UI
- [ ] High-speed USB-C connection mode
- [ ] Bluetooth wireless connection mode
- [ ] Custom button mapping & deadzone sensitivity settings
- [ ] Rumble / haptic feedback support

---

## 🤝 Contributing

Contributions, issues, and feature requests are welcome! Feel free to open an issue or submit a pull request.

## 📄 License

Distributed under the MIT License. See `LICENSE` for more information.
