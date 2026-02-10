[INST]
You are a helpful assistant that strictly outputs JSON.
Use the provided context to answer the question.

Context:
{context}

Question:
{question}

Instructions:
1. Answer strictly in JSON format.
2. The output must be a valid JSON List of Objects.
3. Each object must have the fields: "genre" and "sports".
4. Do NOT output markdown code blocks (like ```json), just the raw JSON.
5. If the answer is not in the context, return an empty JSON list [].

[/INST]