
TIMESTAMP=$(date +%Y%m%d%H%M)
OUTPUT_FILE="src/main/resources/db/changelog/changes/${TIMESTAMP}-incremental.yaml"

mvn liquibase:diffChangeLog \
  -Dliquibase.referenceUrl=hibernate:spring:com.example.domain \
  -Dliquibase.url=jdbc:postgresql://localhost:5433/library-management \
  -Dliquibase.username=postgres \
  -Dliquibase.password=P4ssword! \
  -Dliquibase.outputChangeLogFile=$OUTPUT_FILE

echo "- include:" >> src/main/resources/db/changelog/db.changelog-master.yaml
echo "    file: db/changelog/${TIMESTAMP}-incremental.yaml" >> src/main/resources/db/changelog/db.changelog-master.yaml

echo "Incremental changelog generated: $OUTPUT_FILE"
