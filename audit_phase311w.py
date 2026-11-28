import os
import zipfile
import hashlib
import time

print("========================================")
print("PHASE 3.11W: EXTENDED RELEASE ARTIFACT SEARCH")
print("========================================")

search_roots = [
    ".",
    "/Volumes/DevelopmentSSD/Android/Projects/GitHub",
    "/Users/mohammadasifzafar/Downloads",
    "/Users/mohammad-asif-zafar/Documents",
    "release",
    "assets_backup"
]

historical_baseline = "11cc8a412edc62cb351866d6a0fb101999c5346bd06c26716e58c141703a00c7"

candidates = []
zip_archives = []
inaccessible_locations = []

for root_dir in search_roots:
    abs_root = os.path.abspath(root_dir)
    if not os.path.exists(abs_root):
        continue
    try:
        for root, dirs, files in os.walk(abs_root):
            # Skip heavy build output directories if not needed, but check release/backup/parent folders
            for f in files:
                lower_f = f.lower()
                full_path = os.path.join(root, f)
                if lower_f.endswith(".aab"):
                    candidates.append(full_path)
                elif lower_f.endswith(".zip"):
                    zip_archives.append(full_path)
    except Exception as e:
        inaccessible_locations.append(f"{abs_root}: {str(e)}")

print(f"Discovered AAB candidates: {candidates}")
print(f"Discovered ZIP archives: {zip_archives}")

candidate_reports = []
historical_found = False

for path in candidates:
    try:
        size = os.path.getsize(path)
        mtime = time.ctime(os.path.getmtime(path))
        with open(path, 'rb') as f:
            sha = hashlib.sha256(f.read()).hexdigest()

        match_baseline = (sha == historical_baseline)
        if match_baseline:
            historical_found = True

        candidate_reports.append({
            'path': path,
            'size': size,
            'size_mb': f"{size / (1024*1024):.2f} MB",
            'mtime': mtime,
            'sha256': sha,
            'match_baseline': match_baseline
        })
    except Exception as e:
        inaccessible_locations.append(f"{path}: {str(e)}")

# Inspect ZIP archives for contained AABs without extracting
zip_reports = []
for zpath in zip_archives:
    try:
        contained_aabs = []
        with zipfile.ZipFile(zpath, 'r') as z:
            for name in z.namelist():
                if name.lower().endswith(".aab"):
                    contained_aabs.append(name)
        if contained_aabs:
            zip_reports.append({
                'path': zpath,
                'contained_aabs': contained_aabs
            })
    except:
        pass

# Generate Report Text
report_text = f"""PHASE 3.11W: EXTENDED RELEASE ARTIFACT SEARCH REPORT
======================================================
1. Exact Search Roots Inspected:
"""
for r in search_roots:
    report_text += f" - {os.path.abspath(r)}\n"

report_text += f"""
2. Candidate AAB Paths & Hashes:
"""

for rep in candidate_reports:
    report_text += f"""
 - Path: {rep['path']}
   Size: {rep['size_mb']} ({rep['size']:,} bytes)
   Last Modified: {rep['mtime']}
   SHA-256: {rep['sha256']}
   Historical Match (11cc8a...): {rep['match_baseline']}
"""

report_text += f"""
3. Discovered ZIP Archives Containing AABs:
"""
for zr in zip_reports:
    report_text += f" - Archive: {zr['path']} | Contained AABs: {zr['contained_aabs']}\n"

report_text += f"""
4. Inaccessible Locations:
"""
if inaccessible_locations:
    for il in inaccessible_locations:
        report_text += f" - {il}\n"
else:
    report_text += " - None.\n"

if not historical_found:
    report_text += "\nHistorical release artifact not located in the inspected local locations.\n"

with open('phase311W_extended_release_search.txt', 'w', encoding='utf-8') as f:
    f.write(report_text)

print("\nphase311W_extended_release_search.txt generated successfully.")
print("========================================")
print("PHASE 3.11W INVESTIGATION COMPLETED")
print("========================================")
