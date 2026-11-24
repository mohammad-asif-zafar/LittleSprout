import os
import hashlib
from collections import defaultdict

audio_dir = "shared/src/commonMain/composeResources/files"

target_files = [
    "mixkit-playground-fun-12.mp3",
    "orbidino_music_twelen.mp3",
    "mixkit-just-kidding-11.mp3",
    "orbidino_music_six.mp3",
    "mixkit-lullaby-1.mp3",
    "orbidino_music_nine.mp3",
    "mixkit-jumping-around-8.mp3",
    "orbidino_music_five.mp3",
    "mixkit-dance-with-me-3.mp3",
    "orbidino_music_one.mp3"
]

print("--- Audio File Hash & Size Investigation ---")
hash_map = defaultdict(list)
file_details = []

for filename in sorted(os.listdir(audio_dir)):
    if filename.endswith(".mp3") or filename.endswith(".wav"):
        filepath = os.path.join(audio_dir, filename)
        size = os.path.getsize(filepath)

        # Compute SHA-256 hash
        hasher = hashlib.sha256()
        with open(filepath, 'rb') as f:
            buf = f.read()
            hasher.update(buf)
        file_hash = hasher.hexdigest()

        hash_map[file_hash].append(filename)
        file_details.append((filename, size, file_hash))

        if filename in target_files or size > 2 * 1024 * 1024:
            print(f"{filename}: {size / (1024*1024):.2f} MB | SHA-256: {file_hash[:16]}...")

print("\n--- Duplicate Check (Exact SHA-256 Matches) ---")
duplicates_found = False
for h, filenames in hash_map.items():
    if len(filenames) > 1:
        duplicates_found = True
        print(f"Exact duplicates (Hash {h[:12]}...): {filenames}")

if not duplicates_found:
    print("No exact duplicate files found among audited audio files.")
