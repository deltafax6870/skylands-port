package net.mcreator.flyingstuff.client.renderer.geo;

import com.geckolib.constant.dataticket.DataTicket;
import com.geckolib.renderer.base.GeoRenderState;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;

public final class SkyGeoBlockRenderState extends BlockEntityRenderState implements GeoRenderState {
    private final Map<DataTicket<?>, Object> data = new HashMap<>();
    @Override
    public Map<DataTicket<?>, Object> getDataMap() { return data; }
}
