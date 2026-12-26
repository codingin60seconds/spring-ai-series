#!/usr/bin/env bash
# Lists the model ids Groq offers (the key comes from the GROQ_API_KEY environment variable).
curl -s https://api.groq.com/openai/v1/models -H "Authorization: Bearer $GROQ_API_KEY" \
  | python -c "import json,sys; [print(i) for i in sorted(m['id'] for m in json.load(sys.stdin)['data'])]"
