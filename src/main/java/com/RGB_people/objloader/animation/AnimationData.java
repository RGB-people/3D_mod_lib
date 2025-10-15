package com.RGB_people.threedmodellib.animation;

import java.util.ArrayList;
import java.util.List;

public class AnimationData {
    private final String name;
    private final float duration;
    private final boolean loop;
    private final List<Keyframe> keyframes;
    private boolean playing = false;
    private float currentTime = 0.0f;

    public AnimationData(String name, float duration, boolean loop) {
        this.name = name;
        this.duration = duration;
        this.loop = loop;
        this.keyframes = new ArrayList<>();
    }

    public void addKeyframe(Keyframe keyframe) {
        keyframes.add(keyframe);
    }

    public void play() {
        this.playing = true;
        this.currentTime = 0.0f;
    }

    public void stop() {
        this.playing = false;
    }

    public void update(float deltaTime) {
        if (!playing) return;

        currentTime += deltaTime;

        // Check for keyframe triggers
        for (Keyframe keyframe : keyframes) {
            if (Math.abs(currentTime - keyframe.time) < 0.016f) {
                keyframe.trigger();
            }
        }

        // Loop or stop
        if (currentTime >= duration) {
            if (loop) {
                currentTime = 0.0f;
            } else {
                stop();
            }
        }
    }

    public boolean isPlaying() { return playing; }
    public float getProgress() { return currentTime / duration; }
    public String getName() { return name; }

    public static class Keyframe {
        public final float time;
        public final String event;
        private final Runnable callback;

        public Keyframe(float time, String event, Runnable callback) {
            this.time = time;
            this.event = event;
            this.callback = callback;
        }

        public void trigger() {
            if (callback != null) {
                callback.run();
            }
        }
    }
}
