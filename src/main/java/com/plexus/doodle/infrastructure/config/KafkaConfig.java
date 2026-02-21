package com.plexus.doodle.infrastructure.config;

import com.plexus.doodle.infrastructure.adapter.out.kafka.producer.avro.AssignMeetingToSlotEventAvro;
import io.confluent.kafka.serializers.KafkaAvroDeserializer;
import io.confluent.kafka.serializers.KafkaAvroSerializer;
import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.clients.producer.ProducerConfig;
import org.apache.kafka.common.serialization.StringDeserializer;
import org.apache.kafka.common.serialization.StringSerializer;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.annotation.EnableKafka;
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
import org.springframework.kafka.core.*;

import java.util.HashMap;
import java.util.Map;

@EnableKafka
@Configuration
public class KafkaConfig {

	@Value("${spring.kafka.bootstrap-servers:localhost:9092}")
	private String bootstrapServers;

	@Value("${spring.kafka.consumer.group-id:calendar-doodle-group}")
	private String groupId;

	@Value("${spring.kafka.properties.schema.registry.url:http://localhost:8081}")
	private String schemaRegistryUrl;

	// Producer Configuration
	@Bean
	public ProducerFactory<String, AssignMeetingToSlotEventAvro> producerFactory() {
		final Map<String, Object> configProps = new HashMap<>();
		configProps.put(ProducerConfig.BOOTSTRAP_SERVERS_CONFIG, this.bootstrapServers);
		configProps.put(ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG, StringSerializer.class);
		configProps.put(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, KafkaAvroSerializer.class);
		configProps.put("schema.registry.url", this.schemaRegistryUrl);
		return new DefaultKafkaProducerFactory<>(configProps);
	}

	@Bean
	public KafkaTemplate<String, AssignMeetingToSlotEventAvro> kafkaTemplate() {
		return new KafkaTemplate<>(this.producerFactory());
	}

	// Consumer Configuration
	@Bean
	public ConsumerFactory<String, AssignMeetingToSlotEventAvro> consumerFactory() {
		final Map<String, Object> configProps = new HashMap<>();
		configProps.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, this.bootstrapServers);
		configProps.put(ConsumerConfig.GROUP_ID_CONFIG, this.groupId);
		configProps.put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class);
		configProps.put(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG, KafkaAvroDeserializer.class);
		configProps.put("schema.registry.url", this.schemaRegistryUrl);
		configProps.put("specific.avro.reader", true);
		return new DefaultKafkaConsumerFactory<>(configProps);
	}

	@Bean
	public ConcurrentKafkaListenerContainerFactory<String, AssignMeetingToSlotEventAvro> kafkaListenerContainerFactory() {
		final ConcurrentKafkaListenerContainerFactory<String, AssignMeetingToSlotEventAvro> factory = new ConcurrentKafkaListenerContainerFactory<>();
		factory.setConsumerFactory(this.consumerFactory());
		return factory;
	}
}
