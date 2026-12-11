package net.mcreator.flyingstuff.client.renderer.geo;

import com.geckolib.constant.dataticket.DataTicket;
import com.geckolib.renderer.base.GeoRenderState;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;

/** Immutable entity values are captured before rendering is submitted. */
public final class SkyGeoRenderState extends LivingEntityRenderState implements GeoRenderState {
    private final Map<DataTicket<?>, Object> data = new HashMap<>();
    public String texture;

    @Override
    public Map<DataTicket<?>, Object> getDataMap() { return data; }
}
