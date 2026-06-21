package com.devcastle.course.springai.apps.audio.services;

public interface TextToSpeechService {
    byte[] createNarration(String text);
}
