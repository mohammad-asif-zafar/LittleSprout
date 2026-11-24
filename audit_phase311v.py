import os
import zipfile
import hashlib
import time
import subprocess

print("========================================")
print("PHASE 3.11V: RELEASE ARTIFACT RECOVERY")
print("========================================")

# 5. Git Safety Inspection
git_branch = subprocess.run(["git", "branch", "--show-current"], capture_output=True, text=True).stdout.strip()
git_status = subprocess.run(["git", "status"], capture_output=True, text=True).stdout

print(f"Git Branch: {git_branch}")

# 1. Locate All AAB Files across project and backup directories
aab_paths = []
search_roots = [".", "release", "assets_backup"]
for root_dir in search_roots:
    if os.path.exists(root_dir):
        for root, dirs, files in os.walk(root_dir):
            for f in files:
                if f.lower().endswith(".aab"):
                    aab_paths.append(os.path.abspath(os.path.join(root, f)))

# Deduplicate
aab_paths = list(set(aab_paths))
print(f"Located AAB candidate files: {aab_paths}")

historical_baseline = "11cc8a412edc62cb351866d6a0fb101999c5346bd06c26716e58c141703a00c7"
artifact_records = []
historical_found = False

for path in aab_paths:
    size = os.path.getsize(path)
    mtime = time.ctime(os.path.getmtime(path))
    with open(path, 'rb') as f:
        sha = hashlib.sha256(f.read()).hexdigest()

    match_baseline = (sha == historical_baseline)
    if match_baseline:
        historical_found = True

    lower_path = path.lower()
    if 'intermediates' in lower_path and 'debug' in lower_path:
        classification = "Debug intermediary"
    elif 'intermediates' in lower_path and 'release' in lower_path:
        classification = "Release intermediary"
    elif 'outputs/bundle/debug' in lower_path:
        classification = "Debug output"
    elif 'outputs/bundle/release' in lower_path:
        classification = "Release output"
    elif 'release' in lower_path:
        classification = "Release output (Archive)"
    else:
        classification = "Unknown"

    artifact_records.append({
        'path': path,
        'classification': classification,
        'size_bytes': size,
        'size_mb': f"{size / (1024*1024):.2f} MB",
        'mtime': mtime,
        'sha256': sha,
        'match_baseline': match_baseline
    })

# 6. Deliverable Generation
report_text = f"""PHASE 3.11V: RELEASE ARTIFACT RECOVERY INVESTIGATION REPORT
=============================================================
1. Git Safety Inspection:
 - Branch: {git_branch}
 - Status:
{git_status}

2. Discovered Artifact Paths and Classifications:
"""

for rec in artifact_records:
    report_text += f"""
 - Path: {rec['path']}
   Classification: {rec['classification']}
   Size: {rec['size_mb']} ({rec['size_bytes']:,} bytes)
   Last Modified: {rec['mtime']}
   SHA-256: {rec['sha256']}
   Matches Historical Baseline (11cc8a...): {rec['match_baseline']}
"""

report_text += f"""
3. Historical Baseline Result:
 - Historical Baseline SHA-256: {historical_baseline}
 - Original Release Artifact Available: {historical_found}

4. Correction of Phase 3.11U Findings:
 - Phase 3.11U suffered from dictionary key overwrites (keyed by variant string 'debug'/'release' instead of unique paths) and lacked a valid loaded release bundle.
 - This Phase 3.11V investigation confirms that the historical release bundle matching the historical baseline hash was {"found" if historical_found else "not found in active local build output directories"}.

5. Outstanding Risks & Next Actions:
 - Without the original release bundle, binary-level regression comparisons against the exact historical build are limited to source-level and current build artifact inspections.
"""

with open('phase311V_release_artifact_investigation.txt', 'w', encoding='utf-8') as f:
    f.write(report_text)

print("\nphase311V_release_artifact_investigation.txt generated successfully.")
print("========================================")
print("PHASE 3.11V INVESTIGATION COMPLETED")
print("========================================")
