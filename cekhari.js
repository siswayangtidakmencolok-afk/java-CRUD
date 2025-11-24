// Program interaktif: cek hari (if/else, switch, true/false)
const readline = require("readline");

// Buat interface input/output
const rl = readline.createInterface({
  input: process.stdin,
  output: process.stdout,
});

// Minta input dari user
rl.question("Ketik nama hari (contoh: Senin, Selasa, ...): ", function (hari) {
  // Normalisasi input agar huruf besar/kecil tidak masalah
  hari = hari.trim();
  hari = hari.charAt(0).toUpperCase() + hari.slice(1).toLowerCase();

  // Switch/case tentukan hari kerja/libur
  switch (hari) {
    case "Sabtu":
    case "Minggu":
      console.log(hari + " = Hari libur");
      break;
    case "Senin":
    case "Selasa":
    case "Rabu":
    case "Kamis":
    case "Jumat":
      console.log(hari + " = Hari kerja");
      break;
    default:
      console.log("Hari tidak dikenali, coba ketik lagi dengan benar.");
  }

  // If/else untuk pesan khusus
  if (hari === "Senin") {
    console.log("→ Awal minggu, semangat baru!");
  } else if (hari === "Jumat") {
    console.log("→ Menjelang weekend, tetap semangat!");
  }

  // Boolean untuk status
  let isLibur = hari === "Sabtu" || hari === "Minggu";
  if (isLibur) {
    console.log("Status: Santai 😎");
  } else if (["Senin", "Selasa", "Rabu", "Kamis", "Jumat"].includes(hari)) {
    console.log("Status: Kerja 💻");
  }

  rl.close();
});
