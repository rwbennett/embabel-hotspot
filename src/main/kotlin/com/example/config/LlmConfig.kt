package com.example.config

import com.embabel.common.ai.model.LlmOptions

const val NOVA_MICRO_MODEL_NAME = "us.amazon.nova-micro-v1:0"
const val NOVA_PRO_MODEL_NAME = "us.amazon.nova-pro-v1:0"
const val SONNET_3_5_MODEL_NAME = "us.anthropic.claude-3-5-sonnet-20241022-v2:0"
const val SONNET_4_MODEL_NAME = "us.anthropic.claude-sonnet-4-20250514-v1:0"
const val LLAMA_3_3_MODEL_NAME = "us.meta.llama3-3-70b-instruct-v1:0"
const val GPT_OSS_20B_MODEL_NAME = "openai.gpt-oss-20b-1:0"
const val GPT_OSS_120B_MODEL_NAME = "openai.gpt-oss-120b-1:0"

val NOVA_MICRO = LlmOptions(model = NOVA_MICRO_MODEL_NAME)
val NOVA_PRO = LlmOptions(model = NOVA_PRO_MODEL_NAME)
val SONNET_3_5 = LlmOptions(model = SONNET_3_5_MODEL_NAME)
val SONNET_4 = LlmOptions(model = SONNET_4_MODEL_NAME)
val LLAMA_3_3 = LlmOptions(model = LLAMA_3_3_MODEL_NAME)
val GPT_OSS_20B = LlmOptions(model = GPT_OSS_20B_MODEL_NAME)
val GPT_OSS_120B = LlmOptions(model = GPT_OSS_120B_MODEL_NAME)

val LATENCY_OPTIMIZED_SUPPORTED = listOf(NOVA_PRO_MODEL_NAME)
