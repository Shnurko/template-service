#!/usr/bin/env bash

set -euo pipefail

usage() {
    echo "Usage: $0 <project-name> <base.package.name>"
    echo "Example: $0 orders-service com.acme.orders"
}

if [[ $# -ne 2 ]]; then
    usage >&2
    exit 1
fi

PROJECT_NAME="$1"
BASE_PACKAGE="$2"

if [[ ! "$PROJECT_NAME" =~ ^[a-z][a-z0-9-]*$ ]]; then
    echo "Project name must be kebab-case: orders-service" >&2
    exit 1
fi

if [[ ! "$BASE_PACKAGE" =~ ^[a-z][a-z0-9]*(\.[a-z][a-z0-9]*)+$ ]]; then
    echo "Package must be lowercase dot-separated: com.acme.orders" >&2
    exit 1
fi

ROOT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
OLD_PACKAGE="com.example.template"
OLD_GROUP="com.example"
OLD_PACKAGE_PATH="${OLD_PACKAGE//./\/}"
NEW_PACKAGE_PATH="${BASE_PACKAGE//./\/}"

APPLICATION_CLASS="$(printf '%s' "$PROJECT_NAME" | perl -pe 's/(^|-)([a-z])/\U$2/g')"

OLD_APPLICATION_CLASS="TemplateApplication"
OLD_TEST_CLASS="TemplateApplicationTests"
NEW_TEST_CLASS="${APPLICATION_CLASS}Tests"

echo "Initializing $PROJECT_NAME with package $BASE_PACKAGE"

find_text_files() {
    local pattern="$OLD_PACKAGE|$OLD_GROUP|$OLD_APPLICATION_CLASS|template-service"

    if command -v rg >/dev/null 2>&1; then
        rg -l \
            --glob '!build/**' \
            --glob '!.gradle/**' \
            --glob '!*\.jar' \
            --glob '!scripts/init-project.sh' \
            "$pattern" \
            "$ROOT_DIR" || true
        return
    fi

    find "$ROOT_DIR" \
        -type f \
        ! -path "$ROOT_DIR/build/*" \
        ! -path "$ROOT_DIR/.gradle/*" \
        ! -path "$ROOT_DIR/scripts/init-project.sh" \
        ! -name '*.jar' \
        -exec grep -IlE "$pattern" {} + || true
}

while IFS= read -r file; do
    [[ -z "$file" ]] && continue
    perl -0pi -e \
        "s/\Q$OLD_TEST_CLASS\E/$NEW_TEST_CLASS/g; s/\Q$OLD_APPLICATION_CLASS\E/${APPLICATION_CLASS}Application/g; s/\Q$OLD_PACKAGE\E/$BASE_PACKAGE/g; s/\Q$OLD_GROUP\E/$BASE_PACKAGE/g; s/\Qtemplate-service\E/$PROJECT_NAME/g" \
        "$file"
done < <(
    find_text_files
)

for source_root in src/main/kotlin src/test/kotlin; do
    old_dir="$ROOT_DIR/$source_root/$OLD_PACKAGE_PATH"
    new_dir="$ROOT_DIR/$source_root/$NEW_PACKAGE_PATH"

    if [[ -d "$old_dir" ]]; then
        mkdir -p "$(dirname "$new_dir")"
        mv "$old_dir" "$new_dir"
        rmdir "$ROOT_DIR/$source_root/$OLD_PACKAGE_PATH" 2>/dev/null || true
    fi
done

echo "Project initialized. Review README.md and run ./gradlew check."
