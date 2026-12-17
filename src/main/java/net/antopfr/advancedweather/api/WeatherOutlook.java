package net.antopfr.advancedweather.api;

import net.antopfr.advancedweather.weather.WeatherTypes;

/**
 * Most likely weather a given time ahead, as returned by
 * {@link AdvancedWeatherAPI#getOutlook(net.minecraft.server.level.ServerLevel, int)}.
 *
 * @param type         most likely weather at that time
 * @param confidence   share of simulated futures ending on {@code type}, in percent (5-98);
 *                     it falls the further ahead you look
 * @param minutesAhead minutes ahead this outlook is for, after clamping
 */
public record WeatherOutlook(WeatherTypes type, float confidence, int minutesAhead) {}
