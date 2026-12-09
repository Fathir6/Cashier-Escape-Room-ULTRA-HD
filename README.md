<div align="left">

# Cashier Escape Room ULTRA HD

**Aplikasi kasir terminal dengan struktur data dan algoritma pengurutan buatan sendiri — sekaligus repositori ujian alur kerja GitHub.**

[![Java](https://img.shields.io/badge/Java-fed001?style=for-the-badge&logo=openjdk&logoColor=1a1a00)](https://openjdk.org)
[![GitHub_Actions](https://img.shields.io/badge/GitHub_Actions-2d2d2d?style=for-the-badge&logo=githubactions&logoColor=fed001)](https://github.com/features/actions)
[![GitHub](https://img.shields.io/badge/GitHub-fed001?style=for-the-badge&logo=github&logoColor=1a1a00)](https://github.com/muhammadzaini213/Cashier-Escape-Room-ULTRA-HD)
[![License](https://img.shields.io/badge/License-2d2d2d?style=for-the-badge)](LICENSE)

</div>

> **DISCLAIMER — bukan proyek open source sungguhan.** Repositori ini adalah ujian untuk latihan fork, branch, commit, issue, pull request, review, dan counter-PR. Tidak ada fitur produksi, tidak ada rilis, dan tidak ada merge oleh peserta. Seluruh issue, PR, dan akun kontributor bersifat fiktif.

## Preview

<p align="center">
  <img src="assets/preview-kasir.svg" width="48%" alt="Menu kasir terminal">
  <img src="assets/preview-struk.svg" width="48%" alt="Struk hasil checkout">
</p>

> Output ASCII dengan pemisah baris `"\n"` eksplisit, sama di Linux, macOS, dan Windows.

## Features

- **Struktur data dari nol:** `MyHashMap` dengan chaining dan resize, `AvlMap` dengan rotasi tunggal/ganda, `MyStack` array dinamis, `MyQueue` linked list.
- **Lima algoritma pengurutan:** merge sort stabil, quick sort pivot tengah, bubble sort legacy, insertion sort, selection sort, plus binary search.
- **Uang selalu `long` rupiah:** tanpa `double`/`float` dan tanpa locale, sehingga hasil deterministik.
- **Build tanpa dependensi:** `java Build.java test` dan `java Build.java run` cukup dengan JDK 17+.
- **Materi ujian GitHub:** 4 quest per peserta lewat PR, counter-PR dihitung quest, maksimal 4 pengklaim per issue.

## Installation

```bash
# 1. Fork repositori ke akun GitHub, lalu clone fork-nya
git clone https://github.com/muhammadzaini213/Cashier-Escape-Room-ULTRA-HD.git

# 2. Masuk ke folder proyek
cd Cashier-Escape-Room-ULTRA-HD

# 3. Pastikan JDK 17 atau lebih baru tersedia
java -version
```

## Usage

```bash
# 1. Jalankan seluruh tes publik
java Build.java test

# 2. Jalankan aplikasi kasir (menu angka)
java Build.java run

# 3. Buat branch baru untuk setiap quest
git checkout -b bugfix/hashmap-remove-size
```

Aplikasi memakai menu angka: `1` lihat katalog, `2` tambah barang, `3` hapus barang, `4` undo, `5` atur diskon, `6` lihat struk, `7` checkout, `8` layani antrian, `0` keluar.

## Struktur data

| Type | Content | Fields |
|---|---|---|
| `MyHashMap` | Hash map chaining, resize saat beban > 3/4 | `table`, `size`, `index()` |
| `AvlMap` | Map terurut berbasis AVL | `root`, `size`, `previous`, `height` |
| `MyStack` | Stack array dinamis | `data`, `size` |
| `MyQueue` | Antrian FIFO linked list | `head`, `tail`, `size` |
| `MyMap` | Kontrak map bersama | `put`, `get`, `remove`, `containsKey`, `size`, `keys` |

## Pengurutan

| Type | Content | Fields |
|---|---|---|
| `mergeSort` | Stabil, `O(n log n)` | array bantu `tmp` |
| `quickSort` | Pivot tengah untuk data terurut | rekursi `lo..hi` |
| `bubbleSort` | Legacy, stabil | `pass`, `i` |
| `insertionSort` | Stabil, cocok data kecil | `key`, `j` |
| `selectionSort` | Tidak stabil | `min` |
| `binarySearch` | Array terurut | `lo`, `hi`, `mid` |

## Quest ujian

| Type | Content | Fields |
|---|---|---|
| Bug | Perbaikan struktur data atau sorting | tes regresi gagal di `main` |
| Fitur kecil | Menu, ringkasan, utilitas | perilaku + tes |
| Fitur kompleks | Struktur atau integrasi besar | desain singkat + tes |
| Counter PR | Sanggahan PR lama | tes gagal di branch PR lama |

Setiap issue maksimal diklaim 4 peserta. Komentar hanya untuk klaim; penilaian hanya dari pull request. Repositori ini berisi 142 issue dan 105 PR lama sebagai bahan quest dan sanggahan.

## Project structure

```
.
├── Build.java                 # build + test runner tanpa Maven/Gradle
├── src/main/java/toko/        # aplikasi dan struktur data
│   ├── ds/                    # MyHashMap, AvlMap, MyStack, MyQueue, MyMap
│   ├── sort/                  # Sorter
│   └── *.java                 # Catalog, Cart, Money, Receipt, OrderQueue, Main
├── src/test/java/toko/        # tes publik + testkit mini
├── assets/                    # gambar pratinjau README
└── .github/workflows/         # CI
```

> Issue dan pull request lama sudah tersedia di GitHub, bukan sebagai berkas di repositori ini.

> Tes tersembunyi milik pengelola dipakai untuk menilai PR; menghapus atau melemahkan tes publik dianggap pelanggaran.

> Alur berhenti di fork → branch → fix → PR. Tidak ada merge; penilaian dilakukan pada head PR.

## License

Materi ujian internal. Bukan proyek produksi dan tidak dimaksudkan untuk dipakai di luar kegiatan pembelajaran.
